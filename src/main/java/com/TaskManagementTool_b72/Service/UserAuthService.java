package com.TaskManagementTool_b72.Service;

import java.util.Date;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.TaskManagementTool_b72.DTO.AuthResponseDTO;
import com.TaskManagementTool_b72.DTO.LoginRequestDTO;
import com.TaskManagementTool_b72.DTO.RegisterRequestDTO;
import com.TaskManagementTool_b72.Entity.UserAuth;
import com.TaskManagementTool_b72.Repository.UserAuthRepository;
import com.TaskManagementTool_b72.Security.JWTUtil;
import com.TaskManagementTool_b72.Security.TokenBlockService;

import jakarta.servlet.http.HttpServletRequest;

@Service
public class UserAuthService {

    @Autowired
    private UserAuthRepository userRepo;

    @Autowired
    private JWTUtil jwtUtil;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private EmailLogService emailService;

    @Autowired
    private TokenBlockService tokenBlock;

    // Register
    public AuthResponseDTO register(RegisterRequestDTO register) {

        Optional<UserAuth> exist =
                userRepo.findByUserOfficialEmail(register.userOfficialEmail);

        if (exist.isPresent()) {
            throw new RuntimeException("User already exists");
        }

        UserAuth user = new UserAuth();

        user.setUserName(register.userName);
        user.setUserOfficialEmail(register.userOfficialEmail);
        user.setPassword(passwordEncoder.encode(register.password));
        user.setRole(register.role);

        userRepo.save(user);

        String token = jwtUtil.generateToken(user);

        return new AuthResponseDTO(
                token,
                "User registered successfully"
        );
    }

    // Login
    public String login(LoginRequestDTO login) {

        UserAuth user = userRepo.findByUserOfficialEmail(
                login.userOfficialEmail
        ).orElseThrow(() ->
                new RuntimeException("User not found"));

        if (!passwordEncoder.matches(
                login.password,
                user.getPassword())) {

            throw new RuntimeException("Invalid credentials");
        }

        return jwtUtil.generateToken(user);
    }

    // Forgot Password
    public void forgotPassword(String email) {

        UserAuth user = userRepo.findByUserOfficialEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        String token = UUID.randomUUID().toString();

        user.setResetToken(token);

        user.setResetTokenExpiry(
                new Date(System.currentTimeMillis() + 10 * 60 * 1000)
        );

        userRepo.save(user);

        emailService.sendResetPasswordEmail(email, token);
    }

    // Reset Password
    public void resetPassword(String token, String newPassword) {

        UserAuth user = userRepo.findByResetToken(token)
                .orElseThrow(() ->
                        new RuntimeException("Invalid token"));

        if (user.getResetTokenExpiry().before(new Date())) {

            throw new RuntimeException("Token expired");
        }

        user.setPassword(passwordEncoder.encode(newPassword));

        user.setResetToken(null);
        user.setResetTokenExpiry(null);

        userRepo.save(user);
    }

    // Logout
    public String logout(HttpServletRequest request) {

        String header = request.getHeader("Authorization");

        String token = jwtUtil.extractToken(header);

        if (token != null) {
            tokenBlock.blockListToken(token);
        }

        return "Logged Out Successfully";
    }
}
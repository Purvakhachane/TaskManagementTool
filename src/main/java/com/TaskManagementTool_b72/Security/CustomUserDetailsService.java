package com.TaskManagementTool_b72.Security;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.TaskManagementTool_b72.Entity.UserAuth;
import com.TaskManagementTool_b72.Enum.Permission;
import com.TaskManagementTool_b72.Repository.UserAuthRepository;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private UserAuthRepository userRepo;

    @Override
    public UserDetails loadUserByUsername(String userOfficialEmail)
            throws UsernameNotFoundException {

        UserAuth user = userRepo.findByUserOfficialEmail(userOfficialEmail)
                .orElseThrow(() ->
                        new UsernameNotFoundException("User not found"));

        Set<Permission> perms =
                RolePermissionConfig
                        .getRoleBasedPermission()
                        .get(user.getRole());

        List<GrantedAuthority> authorities =
                perms.stream()
                        .map(p -> new SimpleGrantedAuthority(p.name()))
                        .collect(Collectors.toList());

        return new org.springframework.security.core.userdetails.User(
                user.getUserOfficialEmail(),
                user.getPassword(),
                authorities
        );
    }

    public UserDetails loadUserByEmail(String email) {
        return loadUserByUsername(email);
    }
}
package com.TaskManagementTool_b72.Entity;

import java.util.Date;
import org.springframework.lang.Nullable;
import com.TaskManagementTool_b72.Enum.Role;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name="user_Auth")

@Data
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder

public class UserAuth {

	public static final String Repo = null;

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private long id;
	
	@Column(nullable=false)
	private String userName;
	
	@Column(nullable=false,unique=true)
	private String userOfficialEmail;
	
	@Column(nullable=false)
	private String password;
	
	@Enumerated(EnumType.STRING)
	private Role role;
	
	private String resetToken;
	private Date resetTokenExpiry;
	

	public String getUserOfficialEmail() {
		// TODO Auto-generated method stub
		return null;
	}

	public Object getRole() {
		// TODO Auto-generated method stub
		return null;
	}

	public @Nullable String getPassword() {
		// TODO Auto-generated method stub
		return null;
	}

	public void setUserName(String userName2) {
		// TODO Auto-generated method stub
		
	}

	public void setUserOfficialEmail(String userOfficialEmail2) {
		// TODO Auto-generated method stub
		
	}

	public void setPassword(@Nullable String encode) {
		// TODO Auto-generated method stub
		
	}

	public void setRole(String role2) {
		// TODO Auto-generated method stub
		
	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getResetToken() {
		return resetToken;
	}

	public void setResetToken(String resetToken) {
		this.resetToken = resetToken;
	}

	public Date getResetTokenExpiry() {
		return resetTokenExpiry;
	}

	public void setResetTokenExpiry(Date resetTokenExpiry) {
		this.resetTokenExpiry = resetTokenExpiry;
	}

	public String getUserName() {
		return userName;
	}

	public void setRole(Role role) {
		this.role = role;
	}

	

	
	// public UserAuth() {}
	/*
	 * public UserAuth(String username,String userOfficialEmail,String password,Role
	 * role, String userName) { 
	 * this.id=id; 
	 * this.userName=userName;
	 * this.userOfficialEmail=userOfficialEmail; 
	 * this.password=password;
	 * this.role=role;
	 *  }
	 */
	
	
	/*
	 * public long getId() { return id; }
	 * 
	 * public void setId(long id) { this.id = id; }
	 * 
	 * public String getUsername() { return username; }
	 * 
	 * public void setUsername(String username) { this.username = username; }
	 * 
	 * public String getUserOfficialEmail() { return userOfficialEmail; }
	 * 
	 * public void setUserOfficialEmail(String userOfficialEmail) {
	 * this.userOfficialEmail = userOfficialEmail; }
	 * 
	 * public String getPassword() { return password; }
	 * 
	 * public void setPassword(String password) { this.password = password; }
	 * 
	 * public Role getRole() { return role; }
	 * 
	 * public void setRole(Role role) { this.role = role; }
	 * 
	 * 
	 * 
	 * 
	 */
	
}

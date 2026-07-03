package com.TaskManagementTool_b72.DTO;

import lombok.*;


@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class RegisterRequestDTO {
	
	public String userName;
	public String userOfficialEmail;
	public String password;
	public String role;
	
	

}

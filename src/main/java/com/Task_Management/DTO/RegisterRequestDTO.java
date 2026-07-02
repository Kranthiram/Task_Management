package com.Task_Management.DTO;

import com.Task_Management.Enum.Role;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RegisterRequestDTO {

	public String userName;
	public String userOfficialEmail;
	public String password;
	public Role role;
}

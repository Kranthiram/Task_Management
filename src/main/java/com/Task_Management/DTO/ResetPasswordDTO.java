package com.Task_Management.DTO;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ResetPasswordDTO {

	public String token;
	public String newPassword;
	
}

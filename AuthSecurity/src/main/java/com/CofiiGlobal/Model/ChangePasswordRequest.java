package com.CofiiGlobal.Model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class ChangePasswordRequest {
	@NotBlank
	private String oldPassword;
	
	@NotBlank
	@Size(min = 7, message = "Password Mut Be More Than 7")
	private String newPassword;

}

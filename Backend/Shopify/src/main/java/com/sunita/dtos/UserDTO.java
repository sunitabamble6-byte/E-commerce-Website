package com.sunita.dtos;

import jakarta.persistence.Column;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class UserDTO 
{
	@Column(nullable = false)
	@Size(min=3, max=10, message="Only 3 to 10 charaters allowed for username")
	private String username;
	
	@Column(nullable = false)
	private String password;

}

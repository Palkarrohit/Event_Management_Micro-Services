package com.example.User.Service.DTO;

import java.security.PrivateKey;
import java.util.Set;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class UserRequestDTO {

	@NotBlank
	private String UserName;
	@NotBlank
	private String Password;
	@NotNull
	private Set<String> Roles;

	public String getUserName() {
		return UserName;
	}

	public void setUserName(String userName) {
		UserName = userName;
	}

	public String getPassword() {
		return Password;
	}

	public void setPassword(String password) {
		Password = password;
	}

	public Set<String> getRoles() {
		return Roles;
	}

	public void setRoles(Set<String> roles) {
		Roles = roles;
	}
}

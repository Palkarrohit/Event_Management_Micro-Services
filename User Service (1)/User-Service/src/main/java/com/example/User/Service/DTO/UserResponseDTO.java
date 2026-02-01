package com.example.User.Service.DTO;

import java.util.Set;

public class UserResponseDTO {
	
	private Long id;
	private String UserName;
	private Set<String> Roles;
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getUserName() {
		return UserName;
	}
	public void setUserName(String userName) {
		UserName = userName;
	}
	public Set<String> getRoles() {
		return Roles;
	}
	public void setRoles(Set<String> roles) {
		Roles = roles;
	}
	
	

}

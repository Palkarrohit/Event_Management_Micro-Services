package com.example.User.Service.Entity;

import java.util.HashSet;
import java.util.Set;

import io.micrometer.core.annotation.Counted;
import jakarta.annotation.Generated;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "roles")
public class Role {
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getRoleName() {
		return roleName;
	}
	public void setRoleName(String roleName) {
		this.roleName = roleName;
	}
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	@Column(unique = true)
	private String roleName;
	
	 @ManyToMany(mappedBy = "roles")
	    private Set<UserEntity> users = new HashSet<>();

	 public Set<UserEntity> getUsers() {
		 return users;
	 }
	 public void setUsers(Set<UserEntity> users) {
		 this.users = users;
	 }

}

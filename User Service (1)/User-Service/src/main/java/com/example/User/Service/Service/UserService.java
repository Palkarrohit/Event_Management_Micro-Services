package com.example.User.Service.Service;

import java.util.List;

import com.example.User.Service.DTO.UserRequestDTO;
import com.example.User.Service.DTO.UserResponseDTO;
import com.example.User.Service.Entity.UserEntity;

public interface UserService {
	
	UserResponseDTO createUser(UserRequestDTO request);
	List<UserResponseDTO> getAllUsers();
	void deleteUser(Long id);

}

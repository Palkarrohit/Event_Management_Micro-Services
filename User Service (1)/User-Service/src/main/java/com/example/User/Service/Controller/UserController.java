package com.example.User.Service.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.User.Service.DTO.UserRequestDTO;
import com.example.User.Service.DTO.UserResponseDTO;
import com.example.User.Service.Service.UserService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/users")
public class UserController {
	
	@Autowired
	private UserService userService;
	
	@PostMapping("/create")
	public ResponseEntity<UserResponseDTO> createUser(@Valid @RequestBody UserRequestDTO request)
	{
		return ResponseEntity.ok(userService.createUser(request));
	}
	
	@GetMapping
	public ResponseEntity<List<UserResponseDTO>> getAlluser()
	{
		return ResponseEntity.ok(userService.getAllUsers());
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<String> deleteUser(@PathVariable Long id)
	{
		userService.deleteUser(id);
		return ResponseEntity.ok("User is successfully Deleted");
	}

}

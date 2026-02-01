package com.example.User.Service.Service;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.GrantedAuthoritiesContainer;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.User.Service.DTO.UserRequestDTO;
import com.example.User.Service.DTO.UserResponseDTO;
import com.example.User.Service.Entity.Role;
import com.example.User.Service.Entity.UserEntity;
import com.example.User.Service.Repository.RolesRepository;
import com.example.User.Service.Repository.UserRepository;

@Service
public class UserServiceImpl implements UserService,UserDetailsService {
	@Autowired
	UserRepository userRepository;
	@Autowired
	RolesRepository rolesRepository;
	
	@Autowired
	private PasswordEncoder passwordEncoder;

	@Override
	public UserResponseDTO createUser(UserRequestDTO request) {
		Set<Role> roleEntities=request.getRoles().stream()
				.map(roleName->rolesRepository.findByRoleName(roleName)
						.orElseThrow(()-> new RuntimeException("Role Not found"+roleName)))
				.collect(Collectors.toSet());
		
		UserEntity user=new UserEntity();
		user.setUserName(request.getUserName());
		user.setPassword(passwordEncoder.encode(request.getPassword()));
		user.setRoles(roleEntities);
		
		UserEntity savedUser=userRepository.save(user);
		
		UserResponseDTO response=new UserResponseDTO();
		response.setId(savedUser.getId());
		response.setUserName(savedUser.getUserName());
		
		Set<String> roleNames= savedUser.getRoles().stream().map(Role::getRoleName)
				.collect(Collectors.toSet());
		response.setRoles(roleNames);
		
		return response;
	}

	@Override
	public List<UserResponseDTO> getAllUsers() {
		
		return userRepository.findAll()
				.stream()
				.map(user->{
					UserResponseDTO dto=new UserResponseDTO();
					dto.setId(user.getId());
					dto.setUserName(user.getUserName());
					dto.setRoles(user.getRoles().stream().map(Role::getRoleName).collect(Collectors.toSet()));
					return dto;
				}).collect(Collectors.toList());
	}

	@Override
	public void deleteUser(Long id) {
		userRepository.deleteById(id);
	}

	@Override
	public UserDetails loadUserByUsername(String username)
	        throws UsernameNotFoundException {

	    UserEntity user = userRepository.findByUserName(username)
	        .orElseThrow(() ->
	            new UsernameNotFoundException("User Not Found: " + username));

	    Set<GrantedAuthority> authorities = user.getRoles().stream()
	        .map(role -> new SimpleGrantedAuthority(role.getRoleName()))
	        .collect(Collectors.toSet());

	    return new org.springframework.security.core.userdetails.User(
	        user.getUserName(),
	        user.getPassword(),
	        authorities
	    );
	}

}

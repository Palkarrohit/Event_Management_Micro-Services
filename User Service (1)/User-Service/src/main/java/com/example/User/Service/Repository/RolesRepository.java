package com.example.User.Service.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.User.Service.Entity.Role;
import com.example.User.Service.Entity.UserEntity;

@Repository
public interface RolesRepository extends JpaRepository<Role, Long> {

	Optional<Role> findByRoleName(String roleName);
}

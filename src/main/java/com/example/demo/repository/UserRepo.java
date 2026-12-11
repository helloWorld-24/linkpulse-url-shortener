package com.example.demo.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.security.core.userdetails.UserDetailsService;

import com.example.demo.contriller.User;

public interface UserRepo extends JpaRepository<User, Long> {
  
	
	Optional<User> findByEmail(String email);
}

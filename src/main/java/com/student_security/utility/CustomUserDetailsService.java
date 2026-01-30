package com.student_security.utility;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Service;

import com.student_security.entity.User;
import com.student_security.repository.UserRepository;

@Service
public class CustomUserDetailsService implements UserDetailsService {

	@Autowired
	UserRepository repo;
	
	@Override
	public UserDetails loadUserByUsername(String username) {
	User user = repo.findByUsername(username).orElseThrow();
	
	return org.springframework.security.core.userdetails.User
	.withUsername(user.getUsername())
	.password(user.getPassword())
	.authorities("USER")
	.build();
	}
}
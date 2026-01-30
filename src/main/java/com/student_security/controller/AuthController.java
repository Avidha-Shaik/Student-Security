package com.student_security.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.student_security.entity.User;
import com.student_security.repository.UserRepository;
import com.student_security.utility.JwtUtil;

@RestController
@RequestMapping("/auth")
public class AuthController {

	@Autowired
	UserRepository repo;
	
	@Autowired
	PasswordEncoder encoder;
	
	@Autowired
	JwtUtil jwtUtil;
	
	@PostMapping("/register")
	public String register(@RequestBody User user) {
		user.setPassword(encoder.encode(user.getPassword()));
		repo.save(user);
		return "User Registered";
	}
	
	@PostMapping("/login")
	public String login(@RequestBody User user) {
		User u = repo.findByUsername(user.getUsername()).orElseThrow();
		if (encoder.matches(user.getPassword(), u.getPassword())) {
			return jwtUtil.generateToken(u.getUsername());
		}
		throw new RuntimeException("Invalid Credentials");
	}
}
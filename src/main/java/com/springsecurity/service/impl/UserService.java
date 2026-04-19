package com.springsecurity.service.impl;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.springsecurity.entity.Users;
import com.springsecurity.repository.UserRepository;

import jakarta.annotation.PostConstruct;

@Service
public class UserService implements IUserService {

	@Autowired
	private UserRepository userRepository;

	@Autowired
	PasswordEncoder passwordEncoder;

	@Override
	public String CreateUser(Users user) {
		
		Optional<Users> savedUser = userRepository.findByUsername(user.getUsername());
		if(savedUser.isPresent()) {
			return "User Already Exist with the given User name : " + user.getUsername();
		}
		user.setPassword(passwordEncoder.encode(user.getPassword()));
		userRepository.save(user);
		return "User Successfully Created";
	}

}

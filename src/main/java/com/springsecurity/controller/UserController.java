package com.springsecurity.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.springsecurity.entity.Users;
import com.springsecurity.service.impl.IUserService;

@RestController
@RequestMapping("/api/v1/user")
public class UserController {
	
	@Autowired
	private IUserService userService;
	
	@PostMapping("/signup")
	public ResponseEntity<String> saveUser(@RequestBody Users user){
		return ResponseEntity.ok(userService.CreateUser(user));
	}
}

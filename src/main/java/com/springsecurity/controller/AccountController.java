package com.springsecurity.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.springsecurity.entity.Account;
import com.springsecurity.service.IAccountService;

@RestController
@RequestMapping("/api/v1/account")
public class AccountController {

	@Autowired
	private IAccountService accountService;

	@GetMapping("/test")
	public String test() {
		return "Get Api Test";
	}

	@PostMapping
	public ResponseEntity<String> createAccount(@RequestBody Account account) {
		return ResponseEntity.status(HttpStatus.CREATED).body(accountService.createAccount(account));
	}

	@GetMapping("/{id}")
	public ResponseEntity<Account> getAccount(@PathVariable Long id) {
		return ResponseEntity.status(HttpStatus.OK).body(accountService.getAccount(id));
	}

	@GetMapping
	public ResponseEntity<List<Account>> getAllAccounts() {
		return ResponseEntity.status(HttpStatus.OK).body(accountService.getAllAccounts());
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<String> deleteAccount(@PathVariable Long id) {
		return ResponseEntity.status(HttpStatus.OK).body(accountService.deleteAccount(id));
	}
}

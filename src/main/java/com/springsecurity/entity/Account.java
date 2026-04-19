package com.springsecurity.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Account {

	@Id
	private Long accountNumber;
//	long randomAccNumber = 1000000000L + new Random().nextInt(900000000);
	private String name;
	private Long mobileNumber;
	private String email;

	public Account() {
	}

	public Account(Long accountNumber, String name, Long mobileNumber, String email) {
		this.accountNumber = accountNumber;
		this.name = name;
		this.mobileNumber = mobileNumber;
		this.email = email;
	}

	public Long getAccountNumber() {
		return accountNumber;
	}

	public void setAccountNumber(Long accountNumber) {
		this.accountNumber = accountNumber;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Long getMobileNumber() {
		return mobileNumber;
	}

	public void setMobileNumber(Long mobileNumber) {
		this.mobileNumber = mobileNumber;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

}

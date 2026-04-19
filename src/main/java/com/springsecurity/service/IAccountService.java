package com.springsecurity.service;

import java.util.List;

import com.springsecurity.entity.Account;

public interface IAccountService {

	String createAccount(Account account);

	Account getAccount(Long id);

	List<Account> getAllAccounts();

	String deleteAccount(Long id);

}

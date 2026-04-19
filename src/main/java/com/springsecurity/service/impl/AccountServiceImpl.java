package com.springsecurity.service.impl;

import java.util.List;
import java.util.Optional;
import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.springsecurity.entity.Account;
import com.springsecurity.repository.AccountRepository;
import com.springsecurity.service.IAccountService;
@Service
public class AccountServiceImpl implements IAccountService {
	
	@Autowired
	private AccountRepository accountRepository;

	@Override
	public String createAccount(Account account) {
		long randomAccNumber = 1000000000L + new Random().nextInt(900000000);
		account.setAccountNumber(randomAccNumber);
		String res = "Some Error";		
		if(accountRepository.save(account) != null) {
			res = "Account is Created";
		}
		return res;
	}

	@Override
	public Account getAccount(Long id) {
		Optional<Account> account = accountRepository.findById(id);
		return account.get();
	}

	@Override
	public List<Account> getAllAccounts() {		
		return accountRepository.findAll();
	}

	@Override
	public String deleteAccount(Long id) {
		accountRepository.deleteById(id);
		return "Deleted Successfully";
	}

}

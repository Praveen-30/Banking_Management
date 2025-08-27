package net.javaguidelines.banking.service;

import java.util.List;

import net.javaguidelines.banking.dto.AccountDto;


public interface AccountService {
	AccountDto createAccount(AccountDto accountDto);
	AccountDto getAccountById(Long id);
	AccountDto deposit(long id , double amount);
	AccountDto withdraw(Long id , double amount);
	List<AccountDto> getAllAccounts();
	void deleteAccount(Long id);
	void deleteSpecificAccountWithMessage(Long id);
	AccountDto changeName(Long id , AccountDto accountDto);

}

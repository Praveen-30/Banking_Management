package net.javaguidelines.banking.service.Impl;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import net.javaguidelines.banking.dto.AccountDto;
import net.javaguidelines.banking.entity.Account;
import net.javaguidelines.banking.mapper.AccountMapper;
import net.javaguidelines.banking.repository.AccountRepository;
import net.javaguidelines.banking.service.AccountService;


@Service
public class AccountServiceImpl implements AccountService {
    
	@Autowired// This is an exam[;e of field injection/
	private AccountRepository accountRepository;
	
	
	/*          //This is an example of contructor injection.
	 *  public AccountServiceImpl(AccountRepository accountRepository) { 
	 * this.accountRepository = accountRepository;  }
	 */
	@Override
	public AccountDto createAccount(AccountDto accountDto) {
		// TODO Auto-generated method stub
		Account account = AccountMapper.mapToAccount(accountDto);
		
		Account savedAccount =accountRepository.save(account);
		return AccountMapper.mapToAccountDto(savedAccount);
		
		
		
		
	}


    @Override
	public AccountDto getAccountById(Long id) {
		// TODO Auto-generated method stub
    	 
    	 Account getAccount=accountRepository.findById(id).orElseThrow(() -> new RuntimeException("Account id is invalid"));
    	
		return AccountMapper.mapToAccountDto(getAccount);
	}

	@Override
	public AccountDto deposit(long id, double amount) {
		// TODO Auto-generated method stub
Account account =accountRepository.findById(id).
orElseThrow(() -> new RuntimeException("Invalid id"));

double total = account.getBalance()+amount;
 
account.setBalance(total);
      Account savedAccount=accountRepository.save(account);

return AccountMapper.mapToAccountDto(account);
	}

	@Override
	public AccountDto withdraw(Long id, double amount) {
		// TODO Auto-generated method stub
		Account account=accountRepository.findById(id).orElseThrow(() -> new RuntimeException("Invalid id"));
		
		if(account.getBalance() < amount)
		{
			throw new RuntimeException("Insufficient Balance");
		}
		
		double total=account.getBalance() - amount;
		account.setBalance(total);
		Account savedAccount =accountRepository.save(account);
		
		return AccountMapper.mapToAccountDto(savedAccount);
	}

	@Override
	public List<AccountDto> getAllAccounts() {
		// TODO Auto-generated method stub
		List<Account> account =accountRepository.findAll();
		return account.stream().map((accounts) -> AccountMapper.mapToAccountDto(accounts)).collect(Collectors.toList());
	}

	@Override
	public void deleteAccount(Long id) {
		// TODO Auto-generated method stub
		Account account=accountRepository.findById(id).orElseThrow(() -> new RuntimeException("Invalid id"));
		accountRepository.deleteById(id);		
	}


	@Override
	public AccountDto changeName(Long id, AccountDto accountDto) {
		// TODO Auto-generated method stub
		Account account = AccountMapper.mapToAccount(accountDto);
		Account account1=accountRepository.findById(id).orElseThrow(() -> new RuntimeException("Invalid id"));
		if(Objects.nonNull(account.getAccountHolderName()) && !"".equalsIgnoreCase(account.getAccountHolderName()))
		{
			account1.setAccountHolderName(account.getAccountHolderName());
		}
		Account savedAc = accountRepository.save(account1);
		
		return AccountMapper.mapToAccountDto(savedAc);
	}


	@Override
	public void deleteSpecificAccountWithMessage(Long id) {
		// TODO Auto-generated method stub
		
		accountRepository.deleteById(id);

	}

}

package net.javaguidelines.banking.controller;

import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import net.javaguidelines.banking.dto.AccountDto;
import net.javaguidelines.banking.service.AccountService;

@RestController

@RequestMapping("/api/accounts")
public class AccountController {

	private AccountService accountService;

	public AccountController(AccountService accountService) {

		this.accountService = accountService;
	}

	@PostMapping("/first")

	public ResponseEntity<AccountDto> addAccount(@RequestBody AccountDto accountDto) {
		AccountDto createdAccount = accountService.createAccount(accountDto);

		return new ResponseEntity<AccountDto>(createdAccount, HttpStatus.CREATED);

	}

	@GetMapping("/{id}")
	public ResponseEntity<AccountDto> receiveAccount(@PathVariable("id") Long id) {

		AccountDto alpha = accountService.getAccountById(id);
		return ResponseEntity.ok(alpha);

	}

	@PutMapping("/deposit/{id}")
	public ResponseEntity<AccountDto> deposit(@PathVariable Long id, @RequestBody Map<String, Double> request) {
		Double amount = request.get("amount");
		AccountDto accountDto = accountService.deposit(id, amount);
		return ResponseEntity.ok(accountDto);

	}
	@PutMapping("/withdraw/{id}")
    public ResponseEntity<AccountDto>withdraw(@PathVariable Long id ,  @RequestBody Map<String,Double> request)
    {
    	double amount = request.get("amount");
    	AccountDto accountDto = accountService.withdraw(id, amount);
		return ResponseEntity.ok(accountDto);
    	
    }
	
	@GetMapping("/getAll")
	public ResponseEntity<List<AccountDto>> getAllAccounts()
	{
		List<AccountDto> allRecord=accountService.getAllAccounts();
		return ResponseEntity.ok(allRecord);
		
	}
	
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<String> deleteById(@PathVariable Long id)
	{
		accountService.deleteAccount(id);
		return new ResponseEntity<String>("Successfully deleted id" + id , HttpStatus.NO_CONTENT);
		
		
	}
	
	@PatchMapping("/name/{id}")
    public ResponseEntity<AccountDto>changeNameOfAccountHolder(@PathVariable Long id ,  @RequestBody AccountDto accountDto)
    {
    	
    	AccountDto accountDto1 = accountService.changeName(id, accountDto);
		return ResponseEntity.ok(accountDto1);
    	
    }
	
	@DeleteMapping("/dlt/{id}")
	
	public String deleteSpecificAccountWithMessage(@PathVariable Long id)
	{  try {
		accountService.deleteSpecificAccountWithMessage(id);
		return "Successfully Deleted"+id;
	}
	catch(Exception e)
	{
		return e.getMessage();
	}
	
	}
	
	
	
}

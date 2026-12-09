package net.javaguides.banking.controller;

import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import net.javaguides.banking.dto.AccountDto;
import net.javaguides.banking.service.AccountService;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {
	private AccountService accountService;
	
public AccountController(AccountService accountService) {
		super();
		this.accountService = accountService;
	}

@PostMapping
public ResponseEntity<AccountDto> addAccount(@RequestBody AccountDto accountDto)
{
	return new ResponseEntity<>(accountService.createAccount(accountDto),HttpStatus.CREATED);
}



@GetMapping("/{id}")
public ResponseEntity<AccountDto> getById(@PathVariable Long id)
{
	AccountDto accountdto =accountService.getAccountById(id);
	return ResponseEntity.ok(accountdto);
}
@PutMapping("/{id}/deposit")
public ResponseEntity<AccountDto> depositamount(@PathVariable Long id,@RequestBody Map<String,Double> request)
{
	AccountDto account=accountService.depositamount(id, request.get("amount"));
	return ResponseEntity.ok(account);
}
@PutMapping("/{id}/withdraw")
public ResponseEntity<AccountDto> withdraw(@PathVariable Long id,@RequestBody Map<String,Double> request)
{
	AccountDto account=accountService.withdraw(id, request.get("amount"));
	return ResponseEntity.ok(account);
}
@GetMapping
public ResponseEntity<List<AccountDto>> allaccount()
{
	List<AccountDto> accounts=accountService.allaccount();
	return ResponseEntity.ok(accounts);
}
@DeleteMapping("/{id}")
public ResponseEntity<String> deleteaccount(@PathVariable Long id)
{
	accountService.deleteaccount(id);
	return ResponseEntity.ok("account delted succesfully");
}

}

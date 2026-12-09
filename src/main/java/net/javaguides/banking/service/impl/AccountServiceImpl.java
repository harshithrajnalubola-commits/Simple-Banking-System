package net.javaguides.banking.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import net.javaguides.banking.dto.AccountDto;
import net.javaguides.banking.entity.Account;
import net.javaguides.banking.mapper.AccountMapper;
import net.javaguides.banking.repository.AccountRepository;
import net.javaguides.banking.service.AccountService;
@Service
public class AccountServiceImpl implements AccountService{
private AccountRepository accountRepository;

	public AccountServiceImpl(AccountRepository accountRepository) {
	super();
	this.accountRepository = accountRepository;
}

	@Override
	public AccountDto createAccount(AccountDto accountDto) {
		// TODO Auto-generated method stub
		Account account=AccountMapper.mapToAccount(accountDto);
		Account savedaccount=accountRepository.save(account);
		return AccountMapper.mapToAccountDto(savedaccount);
	}

	@Override
	public AccountDto getAccountById(Long id) {
		// TODO Auto-generated method stub
		Account account=accountRepository.findById(id).orElseThrow(()->new RuntimeException("Accoun does not exists"));
		return AccountMapper.mapToAccountDto(account);
	}

	@Override
	public AccountDto depositamount(Long id, double amount) {
		// TODO Auto-generated method stub
		
		Account account=accountRepository.findById(id).orElseThrow(()->new RuntimeException("Accoun does not exists"));
		double total=account.getBalance()+amount;
		account.setBalance(total);
		Account taccount=accountRepository.save(account);
		
		return AccountMapper.mapToAccountDto(taccount);
	}

	@Override
	public AccountDto withdraw(Long id, double amount) {
		// TODO Auto-generated method stub
		Account account=accountRepository.findById(id).orElseThrow(()->new RuntimeException("Accoun does not exists"));
		if(account.getBalance()<amount)
		{
			throw new RuntimeException("insufficient balance");
		}
		double total=account.getBalance()-amount;
		account.setBalance(total);
		Account taccount=accountRepository.save(account);
		
		return AccountMapper.mapToAccountDto(taccount);
	}

	@Override
	public List<AccountDto> allaccount() {
		// TODO Auto-generated method stub
		List <Account> accounts=accountRepository.findAll();
		return accounts.stream().map((account)->AccountMapper.mapToAccountDto(account)).collect(Collectors.toList());
	}

	@Override
	public void deleteaccount(Long id) {
		// TODO Auto-generated method stub
	
		
		Account account=accountRepository.findById(id).orElseThrow(()->new RuntimeException("Accoun does not exists"));
		accountRepository.deleteById(id);
	}

	

}

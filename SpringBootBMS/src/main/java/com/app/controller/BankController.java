package com.app.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.app.model.Account;
import com.app.service.BankServiceI;

@RestController
public class BankController {
	@Autowired
	private BankServiceI bs;
	
	@PostMapping("/create")
	public Account create(@RequestBody Account ac) {
		Account a = bs.addaccount(ac);
		return a;
	}
	@GetMapping("/get")
	public List<Account> getAll(){
		List<Account> a  = bs.getAccount();
		return a;
	}
	@PutMapping("/deposit/{accNo}/{amount}")
	public Account depositMoney(@PathVariable("accNo") String accNo, @PathVariable("amount") double amount) {
		Account a = bs.deposit(accNo, amount);
		return a;
	}
	@PutMapping("/withdraw/{accNo}/{amount}")
	public Account withdrawMoney(@PathVariable("accNo") String accNo, @PathVariable("amount") double amount) {
		Account a = bs.withdraw(accNo, amount);
		return a;
	}
	@DeleteMapping("/delete/{accNo}")
	public List<Account> deleteAccount(@PathVariable("accNo") String accNo){
		List<Account> a = bs.delete(accNo);
		return a;
	}
	@GetMapping("/get/{accNo}")
	public Account getAccount(@PathVariable("accNo") String accNo) {
		Account a = bs.getAccount(accNo);
		return a;
	}
	

}

package com.app.service;

import java.util.List;

import com.app.model.Account;

public interface BankServiceI {
	public Account addaccount(Account ac);
	public List<Account> getAccount();
    public Account deposit(String accNo, double amount);
    public Account withdraw(String accNo, double amount);
    public List<Account> delete(String accNo);
    public Account getAccount(String accNo);
}

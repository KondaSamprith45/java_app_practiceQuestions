package com.codegnan.practice;

public class Bank {
	String accountHolder;
	String accountType;
	int accountNumber;
	double balance;
	public Bank(String accountHolder, String accountType, int accountNumber, double balance) {
		super();
		this.accountHolder = accountHolder;
		this.accountType = accountType;
		this.accountNumber = accountNumber;
		this.balance = balance;
	}
	
	
	public String getAccountHolder() {
		return accountHolder;
	}


	public String getAccountType() {
		return accountType;
	}


	public int getAccountNumber() {
		return accountNumber;
	}


	public double getBalance() {
		return balance;
	}


	public void setAccountHolder(String accountHolder) {
		this.accountHolder = accountHolder;
	}


	public void setAccountType(String accountType) {
		this.accountType = accountType;
	}


	public void setAccountNumber(int accountNumber) {
		this.accountNumber = accountNumber;
	}


	public void setBalance(double balance) {
		this.balance = balance;
	}


	public void Deposit(double amount) {
		balance=balance+amount;
		System.out.println("amount deposited is"+amount);
		
	}
	
	public void withdraw(double amount) {
		if(amount<=balance) {
		balance=balance-amount;
		System.out.println("amount withdrawn is "+amount);
		}else {
			System.out.println("insufficient balance");
		}
		
		
			
			
		}
	public void display() {
		System.out.println("account holder is  " +accountHolder);
		System.out.println("account type is "+accountType);
		System.out.println("account number is " +accountNumber);
	}

}

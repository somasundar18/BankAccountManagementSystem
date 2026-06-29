package com.wipro.bams.entity;

public class Account {
   private String account_id;
   private String customer_id;
   private String accountType;
   private double balance;
   public Account(String account_id,String customer_id,String accountType,double balance) {
	this.account_id = account_id;
	this.customer_id = customer_id;
	this.accountType = accountType;
	this.balance = balance;
}

   public String getAccount_id() {
	return account_id;
   }
   
   public void setAccount_id(String account_id) {
	this.account_id = account_id;
   }
   
   public String getCustomer_id() {
	return customer_id;
   }
   
   public void setCustomer_id(String customer_id) {
	this.customer_id = customer_id;
   }
   
   public String getAccountType() {
	return accountType;
   }
   
   public void setAccountType(String accountType) {
	this.accountType = accountType;
   }
   
   public double getBalance() {
	return balance;
   }
   
   public void setBalance(double balance) {
	this.balance = balance;
   }
}

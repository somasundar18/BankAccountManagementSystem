package com.wipro.bams.service;

import java.time.LocalDate;
import java.util.ArrayList;

import com.wipro.bams.entity.Account;
import com.wipro.bams.entity.Customer;
import com.wipro.bams.entity.Transaction;
import com.wipro.bams.util.InvalidCustomerException;
import com.wipro.bams.util.InsufficientBalanceException;
import com.wipro.bams.util.TransactionException;

public class BankService{
    private ArrayList<Customer> customers;
    private ArrayList<Account> accounts;
    private ArrayList<Transaction> transactions;
    public BankService(ArrayList<Customer> customers,ArrayList<Account> accounts,ArrayList<Transaction> transactions){
        this.customers = customers;
        this.accounts = accounts;
        this.transactions = transactions;
    }
    public boolean validateCustomer(String customerId) {
        try{
            for(Customer c : customers){
                if(c.getCustomer_id().equalsIgnoreCase(customerId)){
                    return true;
                }
            }
            throw new InvalidCustomerException();
        } 
        catch(InvalidCustomerException e){
            System.out.println(e.toString());
            return false;
        }
    }
    public Account getAccount(String accountId){
        for(Account a : accounts){
            if(a.getAccount_id().equalsIgnoreCase(accountId)){
                return a;
            }
        }
        return null;
    }
    public Transaction deposit(String accountId, double amount){
        try{
            Account account=getAccount(accountId);
            if(account==null){
                throw new TransactionException();
            }
            if(amount<=0){
                throw new TransactionException();
            }
            double newBalance=account.getBalance()+amount;
            account.setBalance(newBalance);
            String transactionId="T"+(transactions.size()+1);
            String date=LocalDate.now().toString();
            Transaction transaction=new Transaction(transactionId,accountId,"DEPOSIT",amount,date);
            transactions.add(transaction);
            return transaction;
        } 
        catch(TransactionException e){
            System.out.println(e.toString());
            return null;
        }
    }
    public Transaction withdraw(String accountId, double amount){
        try{
            Account account=getAccount(accountId);
            if(account==null){
                throw new TransactionException();
            }
            if(amount<=0){
                throw new TransactionException();
            }
            if(amount>account.getBalance()){
                throw new InsufficientBalanceException();
            }
            double newBalance=account.getBalance()-amount;
            account.setBalance(newBalance);
            String transactionId="T"+(transactions.size()+1);
            String date=LocalDate.now().toString();
            Transaction transaction=new Transaction(transactionId,accountId,"WITHDRAWAL",amount,date);
            transactions.add(transaction);
            return transaction;
        } 
        catch(InsufficientBalanceException e){
            System.out.println(e.toString());
            return null;
        } 
        catch(TransactionException e){
            System.out.println(e.toString());
            return null;
        }
    }
    public void printTransactionHistory(String accountId){
        try{
            Account account=getAccount(accountId);
            if (account==null) {
                throw new TransactionException();
            }
            boolean found=false;
            for(Transaction t : transactions){
                if(t.getAccountId().equalsIgnoreCase(accountId)){
                    found=true;
                    System.out.println("Transaction ID: " + t.getTransactionId());
                    System.out.println("Account ID: " + t.getAccountId());
                    System.out.println("Type: " + t.getTransactionType());
                    System.out.println("Amount: " + t.getAmount());
                    System.out.println("Date: " + t.getDate());
                }
            }
            if(!found){
                System.out.println("No transactions found for this account");
            }
            System.out.println("Current Balance: " + account.getBalance());
        } 
        catch(TransactionException e){
            System.out.println(e.toString());
        }
    }
}
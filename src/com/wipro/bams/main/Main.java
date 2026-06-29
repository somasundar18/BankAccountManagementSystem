package com.wipro.bams.main;
import java.util.Scanner;
import java.util.ArrayList;

import com.wipro.bams.entity.Account;
import com.wipro.bams.entity.Customer;
import com.wipro.bams.entity.Transaction;
import com.wipro.bams.service.BankService;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Customer>customers=new ArrayList<>();
        customers.add(new Customer("C101","Sundar","9876543210"));
        customers.add(new Customer("C102","Rahul","1234567890"));
        ArrayList<Account>accounts=new ArrayList<>();
        accounts.add(new Account("A101","C101","Savings",100000.0));
        accounts.add(new Account("A102","C102","Current",50000.0));
        ArrayList<Transaction>transactions=new ArrayList<>();
        BankService service=new BankService(customers,accounts,transactions);
        System.out.print("Enter customerID: ");
        String customerId=sc.next();
        boolean validateCustomer=service.validateCustomer(customerId);
        if(!validateCustomer) {
        	sc.close();
        	return;
        }
        System.out.println("Customer validated!");
        boolean accountfound=false;
        for(Account a:accounts) {
        	if(a.getCustomer_id().equalsIgnoreCase(customerId)){
        		accountfound=true;
        		System.out.println("Account Id: "+a.getAccount_id());
        		System.out.println("Account Type: "+a.getAccountType());
        		System.out.println("Balance: "+a.getBalance());
        	}
        }
        if(!accountfound){
            System.out.println("No account found");
            sc.close();
            return;
        }
        System.out.print("Enter Account ID: ");
        String accountId=sc.next();
        Account account=service.getAccount(accountId);
        if(account==null){
            System.out.println("Invalid account ID!");
            sc.close();
            return;
        }
        if(!account.getCustomer_id().equalsIgnoreCase(customerId)){
            System.out.println("This account does not belong to this customer!");
            sc.close();
            return;
        }
        int choice;
        do {
            System.out.println();
            System.out.println("BANK MENU");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Check Balance");
            System.out.println("4. Transaction History");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice=sc.nextInt();
            switch(choice){
                case 1:
                    System.out.print("Enter deposit amount: ");
                    double depositAmount=sc.nextDouble();
                    Transaction depositTransaction=service.deposit(accountId, depositAmount);
                    if (depositTransaction!=null) {
                        System.out.println("Deposit Successful!");
                        System.out.println("Transaction ID: "+depositTransaction.getTransactionId());
                    }
                    break;
                case 2:
                    System.out.print("Enter withdrawal amount: ");
                    double withdrawAmount=sc.nextDouble();
                    Transaction withdrawTransaction = service.withdraw(accountId, withdrawAmount);
                    if(withdrawTransaction!=null){
                        System.out.println("Withdrawal Successful!");
                        System.out.println("Transaction ID: "+withdrawTransaction.getTransactionId());
                    }
                    break;
                case 3:
                    System.out.println("Current Balance: "+account.getBalance());
                    break;
                case 4:
                    System.out.println("Transaction History");
                    service.printTransactionHistory(accountId);
                    break;
                case 5:
                    System.out.println("Thank you");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 5);
        sc.close();
    }
}
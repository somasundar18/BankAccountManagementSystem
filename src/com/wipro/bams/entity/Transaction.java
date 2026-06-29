package com.wipro.bams.entity;

public class Transaction {
    private String transactionId;
    private String accountId;
    private String transactionType;
    private double amount;
    private String date;
    public Transaction(String transactionId, String accountId, String transactionType, double amount, String date) {
        this.transactionId = transactionId;
        this.accountId = accountId;
        this.transactionType = transactionType;
        this.amount = amount;
        this.date = date;
    }
    public String getTransactionId() {
        return transactionId;
    }
    public String getAccountId() {
        return accountId;
    }
    public String getTransactionType() {
        return transactionType;
    }
    public double getAmount() {
        return amount;
    }
    public String getDate() {
        return date;
    }
}
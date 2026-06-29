package com.wipro.bams.entity;

public class Customer {
 private String customer_id; 
 private String name;
 private String contactNo;
 
 public Customer(String customer_id, String name, String contactNo) {
	this.customer_id = customer_id;
	this.name = name;
	this.contactNo = contactNo;
}
 public String getCustomer_id() {
	 return customer_id;
 }
 public void setCustomer_id(String customer_id) {
	 this.customer_id=customer_id;
 }
 public String getName() {
	 return name;
 }
 public void setName(String name) {
	 this.name=name;
 }
 public String getContactNo() {
	 return contactNo;
 }
 public void setContactNo(String contactNo) {
	 this.contactNo=contactNo;
 }
}

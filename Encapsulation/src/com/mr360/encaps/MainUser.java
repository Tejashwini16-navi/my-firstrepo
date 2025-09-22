package com.mr360.encaps;

public class MainUser {
public static void main(String[] args) {
	BankAccount a=new BankAccount();
	System.out.println(a.getBalanace());
	a.setBalance(2000);
	System.out.println(a.getBalanace());
}
}          

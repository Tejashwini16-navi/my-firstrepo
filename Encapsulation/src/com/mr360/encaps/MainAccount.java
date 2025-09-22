package com.mr360.encaps;

public class MainAccount {
public static void main(String[] args) {
	Account acc=new Account();
	acc.setName("Muktha");
	acc.setBal(6000+100);
	 System.out.println(acc.getBal());
	 System.out.println(acc.getName());
	
}
}

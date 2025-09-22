package com.mr360.encaps;

public class BankAccount {
	private double balance;
	public double getBalanace()
	{
		return this.balance;
	}
	public void setBalance(double bal)
	{
		if(bal>0 && bal%100==0)                                              
			this.balance=this.balance+bal;
			else
				System.out.println("Atm accept only multiples 100s");
		
	}
	

}

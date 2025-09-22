package com;
import java.util.Scanner;
public class ReverseOfNumber {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the digit:");
		int n=sc.nextInt();
		int result=reverseOfDigit(n);
		System.out.println("reverse of num="+n+ ":" +result);
		sc.close();
	}
	
	

	private static int  reverseOfDigit(int n) {
		int rev=0;
		while(n!=0)
		{
			int d=n%10;
		    rev=rev*10+d;
		    n=n/10;
			
		}
		return rev;
	}
	
}

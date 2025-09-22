package com.recursivecoders.programming;

import java.util.Scanner;

public class HappyNumber {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("enter the number");
	int n=sc.nextInt();
	int sum=0 ;
	int t=n;
	
	while(n!=1 && n!=4) {
	while(n>0) {
		int d=n%10;
		sum=sum+d*d;
		n=n/10;
	}
	t=sum;
	}
	if(t==1) 
		System.out.println(t+":is happy number");
	else
		System.out.println(t+":is not a happy number");
}
}

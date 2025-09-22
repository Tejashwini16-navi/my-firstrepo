package com.recursivecoders.programming;

import java.util.Scanner;

public class ArmStrong {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("enter the number");
	int n=sc.nextInt();
	int sum=0, t=n;
	do {
		int d=n%10;
		sum=sum+d*d*d;
		n=n/10;
	}while(n!=0);
	if(sum==t)
		System.out.println(t+":is ArmStrong");
	else
		System.out.println(t+":is not Armstrong");
	sc.close();
}
}

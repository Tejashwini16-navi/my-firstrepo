package com.recursivecoders.programming;

import java.util.Scanner;

public class AverageOfNumber {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("enter the num");
	int n=sc.nextInt();
	int count=0,sum=0;
//	int avg=0;
	do{
		int rem=n%10;
		sum=rem+sum;
		n=n/10;
		count++;
	}while(n!=0);
//	avg=sum/count;
	System.out.println("Average of number:"+sum/count);
	sc.close();
}
}

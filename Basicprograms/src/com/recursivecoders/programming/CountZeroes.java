package com.recursivecoders.programming;

import java.util.Scanner;

public class CountZeroes {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("enter the num");
	int n=sc.nextInt();
	int count=0;
	if(n==0)
		count=1;
	else {
		while(n>0)
		{
			int d=n%10;
			if(d==0)
			count++;
			n=n/10;
		}
		System.out.println(count);
	sc.close();
}
}
}

package com.recursivecoders.programming;

import java.util.Scanner;

public class Biggest {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("enter the biggest nor");
	int a=sc.nextInt();
	int b=sc.nextInt();
	int big=a;
	if(b>big)
		big=b;
	System.out.println("biggest is:"+big);
	
	sc.close();
	
}
}

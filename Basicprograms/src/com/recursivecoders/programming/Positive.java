package com.recursivecoders.programming;

import java.util.Scanner;

//check user entered integer is + or -ve
public class Positive {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("enter the integer");
	int n=sc.nextInt();
	String st="positive";
	if(n<0)
		st="negative";
	System.out.println(n+ ":is a "+st);
	sc.close();
}
}

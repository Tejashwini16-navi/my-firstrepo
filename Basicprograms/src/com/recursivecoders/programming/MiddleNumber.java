package com.recursivecoders.programming;

import java.util.Scanner;

public class MiddleNumber {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("enter the value of a");
	int a=sc.nextInt();
	System.out.println("enter the bvalue of b");
	int b=sc.nextInt();
	System.out.println("enter the value of c");
	int c=sc.nextInt();
	if(a>b && a<c || a<b && a>c)
		System.out.println(a+ ":is middle nor");
	else if(b>a && b<c || b<a && b>c)
		System.out.println(b+ ":is middle nor");
	else
		System.out.println(c+":is middle");
	sc.close();
}
}

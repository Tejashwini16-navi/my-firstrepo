package com.recursivecoders.programming;

import java.util.Scanner;

public class Ascending {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("enter value of a");
	int a =sc.nextInt();
	System.out.println("enter value of b");
	int b =sc.nextInt();
	System.out.println("enter value of c");
	int c =sc.nextInt();
	int big=a;
	if(b>big)
		big=b;
	else if(c>big)
		big=c;
	int small=a;
	if(b<small)
		small=b;
	else if(c<small)
		small=c;
	int mid=(a+b+c)-(big+small);
	System.out.println("Asce:"+small+","+mid+","+big);
	sc.close();
}
}

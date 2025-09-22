package com.rc.exception;
import java.util.*;
public class TryBlock {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("MainMethod started");
	System.out.println("enter the integer values");
	try {
		int a=sc.nextInt();
		int b=sc.nextInt();
		int q=a/b;
		System.out.println("quotient is:"+q);
	}
	catch(InputMismatchException e) {
		System.out.println(e.getMessage());
	}
	catch(ArithmeticException e) {
		System.out.println(e.getMessage());
	}
	System.out.println("Mainmethod end");
	sc.close();
}
}

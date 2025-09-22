package com.rc.exception;
import java.util.InputMismatchException;
import java.util.Scanner;
public class Demo {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Main Method Started");
		System.out.println("Enter the integer value");
		try {
			int n=sc.nextInt();
			System.out.println("entered integer is:"+n);
		}
		catch(InputMismatchException e){
			System.out.println("entered wrong integer");
		}
		System.out.println("Thank You");
		System.out.println("Main method end");
		sc.close();
	}

}

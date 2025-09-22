package com.recursivecoders.programming;
//Read the integer value by ignoring the sign
import java.util.Scanner;

public class ReadInteger {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("enter the integer value");
	int n=sc.nextInt();
	if(n<0)
		n=n*-1;
	System.out.println(n);
	sc.close();
}
}

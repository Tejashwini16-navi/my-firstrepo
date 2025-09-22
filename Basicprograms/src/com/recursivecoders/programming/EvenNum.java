package com.recursivecoders.programming;

import java.util.Scanner;

public class EvenNum {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("enter the integer");
	int n=sc.nextInt();
//	if(n/2*2==n)
//		System.out.println(n+" :is even");
//	else 
//	   System.out.println(n+": is odd");
	sc.close();
	switch(n%2) {
	case 0:System.out.println(n+":is even");
	break;
	case 1:System.out.println(n+":is odd");
	break;
	}
}
}

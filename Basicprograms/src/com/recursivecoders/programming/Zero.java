package com.recursivecoders.programming;

import java.util.Scanner;

public class Zero {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the number");
		int num=sc.nextInt();
		if(num==0)
			System.out.println("entered num is zero");
		else
			System.out.println("non-zero");
		sc.close();
	}

}

package com.recursivecoders.programming;

import java.util.Scanner;

public class Number {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("enter the number");
	int n=sc.nextInt();
	int Tn = 1;
	for(int i=2;i<=n;i++)
	{
		if(Tn%2!=0)
			Tn=Tn*2;
		else
		   Tn=Tn*2+1;
		System.out.println(n+"="+Tn);
	}
	sc.close();
}
}

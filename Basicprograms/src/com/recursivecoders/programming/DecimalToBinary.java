package com.recursivecoders.programming;

import java.util.Scanner;

public class DecimalToBinary {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("enter the decimal nor");
	int dec=sc.nextInt();
	String bin="";
	do {
		int r=dec%2;
		bin=r+bin;
		dec=dec/2;
	}while(dec!=0);
	System.out.println(bin);
	 sc.close();
}
}

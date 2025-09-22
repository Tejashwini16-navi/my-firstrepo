package com.recursivecoders.programming;

import java.util.Scanner;

public class BinaryToDecimal {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("enter the binary num");
	int bin=sc.nextInt();
	int dec=0, pow=1;
	do {
		int r=bin%10;
		dec=dec+r*pow;
		pow=pow*2;
		bin=bin/10;
	}while(bin!=0);
	System.out.println(dec);
	sc.close();
}
}

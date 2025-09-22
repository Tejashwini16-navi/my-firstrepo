package com.recursivecoders.programming;

import java.util.Scanner;

public class DecimalToOctal {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("enter the num");
	int dec=sc.nextInt();
	String bin="";
	do {
		int r=dec%8;
		bin=r+bin;
		dec=dec/8;
	}while(dec!=0);
	System.out.println(bin);
	sc.close();
}
}

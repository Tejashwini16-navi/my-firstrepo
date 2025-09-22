package com.recursivecoders.programming;

import java.util.Scanner;

public class DecimalToHexadecimal {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("enter the num");
	int dec=sc.nextInt();
	String hx="";
	do {
		int r=dec%16;
		if(r<10)
			hx=r+hx;
//		else if(r==10)
//			hx='A'+hx;
//		else if(r==11)
//			hx='B'+hx;
//		else if(r==12)
//			hx='c'+hx;
//		else if(r==13)
//			hx='D'+hx;
//		else if(r==14)
//			hx='E'+hx;
//		else if(r==15)
//			hx='F'+hx;
		else
			hx=(char)(r+55)+hx; //26->1A
		dec=dec/16;
	}while(dec!=0);
	System.out.println(hx);
	sc.close();
}
}

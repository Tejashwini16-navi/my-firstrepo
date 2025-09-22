package com.recursivecoders.programming;

import java.util.Scanner;

public class EvenDigit {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("enter the num");
	int n=sc.nextInt();
	int ecount=0,ocount=0;
	do {
		int d=n%10;
		if(d==2||d==4||d==6||d==8)
		{
			ecount++;
		}else if(d==1||d==3||d==5||d==7||d==9)
			ocount++;
		
		n=n/10;
	}while(n!=0);
	System.out.println(ocount+","+ecount);
	sc.close();
}
}

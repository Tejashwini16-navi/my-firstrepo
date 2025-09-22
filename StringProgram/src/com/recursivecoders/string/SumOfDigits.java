package com.recursivecoders.string;

import java.util.Scanner;

public class SumOfDigits {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("enter the String");
	String st=sc.nextLine();
	int sum=0;
	for(int i=0;i<st.length();i++) {
		char c=st.charAt(i);
		if(c>='0'&& c<='9') {
		    int d=c-'0'; //convert char to its integer value
		    sum=sum+d;
		}
	}
	System.out.println("sum of digits:"+sum);
	sc.close();
}
}

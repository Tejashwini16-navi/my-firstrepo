package com.recursivecoders.string;

import java.util.Scanner;

public class CapSmallProgram {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("enter the string");
	String str=sc.nextLine();
	int alpha=0,digits=0,splc=0;
	for(int i=0;i<str.length();i++) {
		
		char ch=str.charAt(i);
		if(ch>='A'&& ch<='Z'|| ch>='a'&& 	ch<='z')
			alpha++;
		else if(ch>='0'&& ch<='9')
			digits++;
		else
			splc++;
	}
	System.out.println("number of alphabets:"+alpha);
	System.out.println("number of digits:"+digits);
	System.out.println("number of spl characters:"+splc);
	sc.close();
}
}

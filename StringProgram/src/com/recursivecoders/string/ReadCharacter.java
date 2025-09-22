package com.recursivecoders.string;

import java.util.Scanner;

public class ReadCharacter {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("enter the String");
	String str=sc.nextLine();
	System.out.println("enter the character");
	char ch=sc.next().charAt(0);
	int count=0;
	for(int i=0;i<str.length();i++) {
		 char c=str.charAt(i);
		 if(c==ch)
			 count++;
	}
	System.out.println(ch+" present " +count+ " times");
	sc.close();
}
}

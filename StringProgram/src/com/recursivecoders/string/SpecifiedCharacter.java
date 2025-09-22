package com.recursivecoders.string;

import java.util.Scanner;

public class SpecifiedCharacter {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("enter the string");
	String st=sc.nextLine();
	System.out.println("enter the character");
	char ch=sc.next().charAt(0);
	boolean b=false;
	for(int i=0;i<st.length();i++) {
		char c=st.charAt(i);
		if(c==ch)
			b=true;	
	}
	System.out.println(ch+":is present in the string->"+b);
	System.out.println("present "+st.indexOf(ch)+" times");
	sc.close();
}
}

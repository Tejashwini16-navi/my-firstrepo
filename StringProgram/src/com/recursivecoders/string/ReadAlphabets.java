package com.recursivecoders.string;

import java.util.Scanner;

public class ReadAlphabets {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("enter the string");
	String st=sc.nextLine();
	 int vcount=0,ccount=0;
	for(int i=0;i<st.length();i++) {
		char ch=st.charAt(i);
		if(ch=='A'||ch=='E'|| ch=='I'||ch=='O'||ch=='U'||ch=='a'|| ch=='e'|| ch=='i'||ch=='o'||ch=='u')
			vcount++;
		else 
			ccount++;
		sc.close();
	}
	System.out.println(" number of vowels:"+vcount);
	System.out.println(" number of consonants:"+ccount);
}
}

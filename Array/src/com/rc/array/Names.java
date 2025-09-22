package com.rc.array;
import java.util.Scanner;
public class Names {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("enter the names");
	String[] names=new String[5];
	for(int i=0;i<names.length;i++)
	{
		names[i]=sc.next();
	}
	Display.takeNames(names);
	sc.close();
}
}

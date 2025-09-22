package com.recursivecoders.programming;

import java.util.Scanner;

public class BiggestNor {
public static void main(String[] args) {
Scanner sc=new Scanner(System.in);
System.out.println("enter a");
int a=sc.nextInt();
System.out.println("enter b");
int b=sc.nextInt();
System.out.println("enter c");
int c=sc.nextInt();
System.out.println("enter d");
int d=sc.nextInt();
//int big=a;
//if(b>big)
//	big=b;
//if(c>big)
//	big=c;
//if(d>big)
//	big=d;
//System.out.println("Biggest number is:"+big);
//sc.close();
if(a>b && a>c && a>d)
	System.out.println(a+":is biggest");
else if(b>c && b>d)
	System.out.println(b+":is biggest");
else if(c>d)
	System.out.println(c+":is biggest");
else
	System.out.println(d+":is biggest");
sc.close();
}
}

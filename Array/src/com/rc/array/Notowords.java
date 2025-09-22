package com.rc.array;
import java.util.Scanner;
public class Notowords {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("enter the number");
	int n=sc.nextInt();
	sc.close();
	nw(n/10000000,"crore");
	nw(n/100000,"lakh");
	nw(n/1000%100,"thousand");
	nw(n/100%10,"hundred");
	nw(n%100,"");
	}


private static void nw(int x, String st) {
	if(x==0) 
		return;
	String[] w= {"","one","two","three","four","five","six","seven","eight","nine","ten","eleven","twelve","thirteen","fourteen","fifteen","sixteen","seventeen","eighteen","ninteen"};
	String[] y= {"","","twenty","thirty","fourty","fifty","seventy","ninty"};
	if(x<20)
		System.out.println(w[x] +"");
	else
		System.out.println(y[x/10]+w[x%10]+"");
	System.out.println(st);
}
}

package com.rc.wrapper;

public class UnBoxing {
	public static void main(String[] args) {
		Integer a=10;
		int b;
		b=a.intValue();
		 
		int c;
		c=a;
		System.out.println(a.toString());//Non-primitive
		System.out.println(b);
		System.out.println(c);
	}

}

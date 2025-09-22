package com.rc.wrapper;

public class Wrapper {
	public static void main(String[] args) {
		char a='b';
		Character b;
		 b= Character.valueOf(a);
		System.out.println(a);
		System.out.println(b.toString());//Non-primitive
	}

}

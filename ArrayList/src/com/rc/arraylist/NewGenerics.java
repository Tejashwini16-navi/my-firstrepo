package com.rc.arraylist;

import java.util.ArrayList;

public class NewGenerics {
public static void main(String[] args) {
	ArrayList<Object> a1=new ArrayList<>();
	a1.add(10);
	a1.add(null);
	a1.add(20);
	a1.add(0.0);
	System.out.println(a1);
}
}

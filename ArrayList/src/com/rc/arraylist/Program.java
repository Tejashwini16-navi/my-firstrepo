package com.rc.arraylist;

import java.util.ArrayList;

public class Program {
public static void main(String[] args) {
	ArrayList a1=new ArrayList();
	a1.add(10);
	a1.add(20);
	a1.add(30);
	a1.remove(1); //removed 20
	System.out.println(a1);
	
	
	ArrayList a2=new ArrayList();
	a2.add(20);
	a2.add(30);
	a2.add(40);
	a2.removeAll(a1); //removed duplicates[30,30]
	System.out.println(a2);
	
	ArrayList a3=new ArrayList();
	a3.add(30);
	a3.add(50);
	a3.add(40);
	a3.retainAll(a2); //return duplicates[40,40] 30already removed
	System.out.println(a3);
}
}

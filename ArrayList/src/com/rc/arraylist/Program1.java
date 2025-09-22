package com.rc.arraylist;

import java.util.ArrayList;

public class Program1 {
public static void main(String[] args) {
//	ArrayList a1=new ArrayList();
//	a1.add(10);
//	a1.add(25);
//	a1.add(10.5);
//	a1.add("abc");
//	a1.add(null);
//	a1.add(10);
//	a1.add(1,22.5); //it is going to push up the element to the next(jioning)
//	a1.set(0, 'a'); // it is going to replace the element
//	a1.add(7,"xyz"); //6+1=7 so it is jioning
////	a1.add(9,'A'); IndexOutOfBoundsException 
////	a1.set(10, 'z');//IndexOutOfBoundsException
//	System.out.println(a1);
//	System.out.println(a1.size());
	
	ArrayList a1=new ArrayList();
	a1.add(10);
	a1.add(25);
	a1.add(20);
	
	ArrayList a2=new ArrayList();
	a2.add(30);
	a2.add(a1);
//	a2.addAll(a1);
	
	System.out.println(a2);
	System.out.println(a2.size());
//	System.out.println(((ArrayList) a2.get(0)).get(1));
//	System.out.println((ArrayList)a2.get(0)); classcastexception
	System.out.println(a2.get(0));
	
}
}

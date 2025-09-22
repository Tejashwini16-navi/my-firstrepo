package com.rc.arraylist;

import java.util.ArrayList;
import java.util.ListIterator;

public class ListIterator1 {
public static void main(String[] args) {
	ArrayList a1=new ArrayList();
	a1.add(10.5);
	a1.add(20.5);
	a1.add(30.5);
	a1.add(40.5);
	ListIterator li=a1.listIterator();
	
	while(li.hasNext())
		System.out.println(li.next());
	while(li.hasPrevious())
		System.out.println(li.previous());
	
	ArrayList<Object> a2=new ArrayList<Object>(a1);
//	a2.addAll(a1);
	System.out.println(a2);
	
	ListIterator<Object> li2=a2.listIterator(
			);
	while(li2.hasPrevious())
		System.out.println(li2.previous());
	
}
}

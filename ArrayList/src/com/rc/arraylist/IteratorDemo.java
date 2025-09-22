package com.rc.arraylist;

import java.util.ArrayList;
import java.util.Iterator;

public class IteratorDemo {
public static void main(String[] args) {
	
		ArrayList a1=new ArrayList();
		a1.add(20);
		a1.add(10);
		a1.add(30);
		a1.add(40);
		System.out.println(a1);
		
		Iterator itr=a1.iterator();
		System.out.println(itr.hasNext()); //checks true or false
		System.out.println(itr.next()); //fetch values
		
		while(itr.hasNext())
		{
			System.out.println(itr.next());
         }
		while(itr.hasNext())
		{
			System.out.println(itr.next()); //not execute again bcz for hasNext() the statement is false so it comes out of loop
         }
		for(Object o:a1) {
			System.out.println(o);//fetch many times
		}
}
}

package com.rc.comparison;

import java.util.Iterator;
import java.util.TreeSet;

public class Mainperson {
public static void main(String[] args) {
	
	TreeSet<Person> people=new TreeSet<>(new SortByAge());
	people.add(new Person("chutki",40,"dolakpur"));
	people.add(new Person("mighty raju",50,"sky"));
	people.add(new Person("jaggu",30,"forest"));
	
	Iterator<Person> itr=people.iterator();
	while(itr.hasNext()) {
		System.out.println(itr.next());
	}
}
}

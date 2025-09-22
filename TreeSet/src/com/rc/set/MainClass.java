package com.rc.set;

import java.util.ArrayList;
import java.util.Collections;

public class MainClass {
public static void main(String[] args) {
	ArrayList<Person> people=new ArrayList<>();
	people.add(new Employee(123,8000.00,"tom",123456818l));
	people.add(new Student(23,80.70,"jerry",7876456678l));
	people.add(new Student(123,8000.00,"motu",9739062348l));
	people.add(new Employee(435,3000.00,"patlu",67836800l));
	
	Collections.sort(people);
	
	for(Person p:people) {
		System.out.println(p);
	}
}
}

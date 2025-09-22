package com.rc.arraylist;

import java.util.ArrayList;
import java.util.Iterator;

public class MainStudentG {
public static void main(String[] args) {
	ArrayList<Student> studentList=new ArrayList<Student>();
	studentList.add(new Student(123,"xyz",450.00));
	studentList.add(new Student(432,"abc",678.00));
	
	 Iterator<Student> itr=studentList.iterator();
//	 Student res=itr.next();
//	 System.out.println(res);
	 while(itr.hasNext())
		 System.out.println(itr.next());
}
}

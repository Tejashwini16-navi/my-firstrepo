package com.typecasting;

public class Student extends Person {
	String classTime;
	
	   Student(String name,String classTime)
	   {
		   super(name);
		   this.classTime=classTime;
		   
	   }
	public void studying()
	{
		System.out.println(name+" is studying at-"+classTime);
	}

}

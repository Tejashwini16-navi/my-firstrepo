package com.typecasting;

public class Employee extends Person{
	String loginTime;
	Employee(String name,String loginTime)
	{
		super(name);
		this.loginTime=loginTime;
		
	}
	public void working()
	{
		System.out.println(name+"is a logined at-"+loginTime);
	}

}

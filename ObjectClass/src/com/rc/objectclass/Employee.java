package com.rc.objectclass;

public class Employee extends Object {
	int id=10;
	String name="Tom";
	
	public String toString()
	{
		return "id: "+this.id+",name:"+name;
	}
	
	public static void main(String[] args) {
		Employee e=new Employee();
		System.out.println(e);
		System.out.println(e.toString());
	}
}

package com.mr360.chaining;

public class Employee {
	String name;

	public Employee(String name) {
		super();
		this.name = name;
	}
public static void main(String[] args) {
	Employee e1=new Employee("Rohan"); 
System.out.println(e1);
Employee e2=e1;
e2.name="Muttu";
System.out.println(e1.name);
System.out.println(e2.name);//shallow copy
Employee e3=new Employee(e1.name);
e3.name="raghu";
System.out.println(e1.name);
System.out.println(e3.name);//deep copy
}

}

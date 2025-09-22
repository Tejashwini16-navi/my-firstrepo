package com.rc.comparison;

public class Employee {
Integer  id;
String name;
Double sal;
public Employee(Integer id, String name, Double sal) {
	super();
	this.id = id;
	this.name = name;
	this.sal = sal;
}
@Override
public String toString() {
	
	return "Employee [id=" + id + ", name=" + name + ", sal=" + sal + "]";
	
}

}

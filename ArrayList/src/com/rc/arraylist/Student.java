package com.rc.arraylist;

public class Student {
Integer id;
String name;
Double sal;
public Student(Integer id, String name, Double sal) {
	super();
	this.id = id;
	this.name = name;
	this.sal = sal;
}
@Override
public String toString() {
	return "Student [id=" + id + ", name=" + name + ", sal=" + sal + "]";
}

}

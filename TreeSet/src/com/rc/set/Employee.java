package com.rc.set;

public class Employee extends Person{
int id;
double sal;
public Employee(int id, double sal,String name, long mob) {
	super(name,mob);
	this.id = id;
	this.sal = sal;
}
@Override
public String toString() {
	return "Employee [id=" + id + ", sal=" + sal +",name=" +name+ ",mob=" +mob+ "]";
}

}

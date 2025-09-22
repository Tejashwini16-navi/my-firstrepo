package com.rc.set;

public class Student extends Person {
int rollno;
double marks;
public Student(int rollno, double marks,String name, long mob) {
	super(name,mob);
	this.rollno = rollno;
	this.marks = marks;
}
@Override
public String toString() {
	return "Student [rollno=" + rollno + ", marks=" + marks + ",name=" +name+ ",mob=" +mob+ "]";
}

}

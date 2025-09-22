package com.rc.set;

public class Person implements Comparable<Person> {
String name;
Long mob;
public Person(String name, Long mob) {
	super();
	this.name = name;
	this.mob = mob;
}
@Override
public String toString() {
	return "Person [name=" + name + ", mob=" + mob + "]";
}
@Override
public int compareTo(Person p) {
	return this.name.compareTo(p.name);
}
}

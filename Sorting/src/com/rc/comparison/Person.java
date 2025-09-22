package com.rc.comparison;

public class Person implements Comparable<Person> {
String name;
Integer age;
String address;
public Person(String name, Integer age, String address) {
	super();
	this.name = name;
	this.age = age;
	this.address = address;
}
@Override
public String toString() {
	return "Person [name=" + name + ", age=" + age + ", address=" + address + "]";
}
public int compareTo(Person p) {
	return this.name.compareTo(p.name);
}

}

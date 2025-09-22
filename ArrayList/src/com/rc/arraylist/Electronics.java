package com.rc.arraylist;

public class Electronics {
String brand;
String color;
public Electronics(String brand, String color) {
	super();
	this.brand = brand;
	this.color = color;
}
public void switchOn()
{
	System.out.println("processing....");
}
public void switchOff()
{
	System.out.println("shutdown...");
}
}

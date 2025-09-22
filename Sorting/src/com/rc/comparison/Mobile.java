package com.rc.comparison;

public class Mobile implements Comparable<Mobile>{
String brand;
double price;
String color;
public Mobile(String brand, Double price, String color) {
	super();
	this.brand = brand;
	this.price = price;
	this.color = color;
}
@Override
public String toString() {
	return "Mobile [brand=" + brand + ", price=" + price + ", color=" + color + "]";
}
//@Override
//public int compareTo(Mobile m) {
//	return this.price.compareTo(m.price); //for Non-primitive Double price; 
//}
public int compareTo(Mobile m) {
	if(this.price>m.price)
		return 1;
	else if(this.price<m.price)
		return -1;
	else
		return 0;
}
}

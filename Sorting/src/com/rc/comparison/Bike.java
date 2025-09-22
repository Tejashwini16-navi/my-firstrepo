package com.rc.comparison;

public class Bike {
String brand;
String color;
double price;
public Bike(String brand, String color, double price) {
	super();
	this.brand = brand;
	this.color = color;
	this.price = price;
}
@Override
public String toString() {
	return "Bike [brand=" + brand + ", color=" + color + ", price=" + price + "]";
}

@Override 
public boolean equals(Object o)
{
	Bike b=(Bike)o;
	return this.brand.equals(b.brand);
}
@Override
public int hashCode() {
	return 100;
}
}

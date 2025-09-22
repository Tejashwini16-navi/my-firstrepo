package com.rc.objectclass;

public class Product {
	int id;
	String name;
	int noOfProducts;
	public Product(int id, String name, int noOfProducts) {
		this.id = id;
		this.name = name;
		this.noOfProducts = noOfProducts;
	}
	@Override
	public String toString()
	{
		System.out.println("Product id:" +this.id);
		System.out.println("Product name:" +this.name);
		System.out.println("Nor Of Products:"+this.noOfProducts);
		return"";
	}
	@Override
	public boolean equals(Object o)
	{
		Product p=(Product)o;
		return this.id==p.id; 
		
	}
	@Override
	public int hashCode()
	{
		return 5000;
	}
	public static void main(String[] args) {
		Product p1=new Product(101,"Mobile",3);
		Product p2=new Product(102,"Laptop",2);
		System.out.println(p1.toString());
		System.out.println(p2.toString());
		
		System.out.println(p1.equals(p2));
		System.out.println(p1.equals(p1));
		
        System.out.println(p1.hashCode());		
        System.out.println(p2.hashCode());
	}

}

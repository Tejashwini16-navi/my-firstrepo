package com.mr360.abstraction;

public class Animal extends Dog implements Cat,Cow{
	String name;
	Animal(String breed,String name)
	{
		super(breed);
		this.name=name;
	}
	
	public void bark()
	{
		System.out.println(breed+","+name);
		System.out.println("Dog is barking...");
	}

	public void meow()
	{
		System.out.println("Cat is screaming like meow meow...");
	}
	public void amba()
	{
		System.out.println("cow is ambaaa...");
	}
}

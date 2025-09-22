package com.overloading;

public class MainOverload {

	public static void main(String[] args) {
		Animal a = new Dog();
		Dog d = (Dog) a;
		d.bark();
	}

}

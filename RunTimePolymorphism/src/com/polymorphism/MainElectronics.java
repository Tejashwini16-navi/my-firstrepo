package com.polymorphism;

public class MainElectronics {

	public static void main(String[] args) {
		Electronics e=new Mobile();
		Laptop l=(Laptop)e;
		l.powerbutton();
		l.coding();
		System.out.println("new Laptop() instanceof  Electronics");
//		Electronics e=new Mobile();
//		Mobile m=(Mobile)e;
//		m.powerbutton();
//		m.call();

	} 
	

}

package com.typecasting;

public class Rapid extends BookingApp {
	Rapid(String pickPoint,String dropPoint)
	{
		super(pickPoint,dropPoint);
		
	}
	void booking() {
		System.out.println(pickPoint+":is the pickPoint");
		 System.out.println(dropPoint+":is the dropPint");
		
	}

}
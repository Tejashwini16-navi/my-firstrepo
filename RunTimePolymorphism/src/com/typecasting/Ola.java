package com.typecasting;

public class Ola extends BookingApp {
	
	Ola(String pickPoint,String dropPoint)
	{
		super(pickPoint,dropPoint);
		
	}
	void booking() {
		System.out.println(pickPoint+":is the pickPoint");
		 System.out.println(dropPoint+":is the dropPint");
		
	}

}

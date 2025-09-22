package com.typecasting;

public class BookingApp {
	String pickPoint;
	String dropPoint;
	
	  BookingApp(String pickPoint,String dropPoint)
	  {
		  this.pickPoint=pickPoint;
		  this.dropPoint=dropPoint;
		  
	  }
 void booking()
 {
	 System.out.println(pickPoint+":is the pickPoint");
	 System.out.println(dropPoint+":is the dropPint");
 }
}

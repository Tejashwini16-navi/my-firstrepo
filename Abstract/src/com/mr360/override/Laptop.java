package com.mr360.override;

public class Laptop extends Product implements Electronics {
	
String processor;

	  Laptop(int id,String brand,String processor)
	  {
		  super(id,brand);
		  this.processor=processor;
	  }

	  public void switchOn()
	  {
		  System.out.println("Laptop is processing...");
		  System.out.println(id+","+brand+","+processor);
	  }
	  public void switchOff()
	  {
		  System.out.println("laptop is shutdown");
		  
	  }
	  void coding()
	  {
		  System.out.println("coding...");
	  }
}

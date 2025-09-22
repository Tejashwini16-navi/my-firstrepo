package com.mr360.override;

public abstract class Person {
	String name;
	long mob;
	String email;
	  Person(String name,long mob,String email)
	  {
		  this.name=name;
		  this.mob=mob;
		  this.email=email;
	  }
	  
	  public abstract void details();
}

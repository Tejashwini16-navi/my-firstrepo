package com.rc.objectclass;

public class Employe {
	int id;
	String name;
	double sal;
	public Employe(int id, String name, double sal) {
		this.id = id;
		this.name = name;
		this.sal = sal;
	}
	public String toString()
	{
      System.out.println("Employee is:"+this.id);
      System.out.println("employee name is:"+this.name);
	  return "";
	}
	public boolean equals(Object o)
	{
		Employe e=(Employe)o;//Object o=e2(new Employe());
		return this.id==e.id && this.name==e.name;
		
	}
	
public static void main(String[] args) {
	Employe e1=new Employe(45 ,"Rama", 20000);
	Employe e2=new Employe(67,"Seeta",30000);
	System.out.println(e1.toString());
	System.out.println(e2);
	System.out.println(e1.equals(e2));
	
}
}

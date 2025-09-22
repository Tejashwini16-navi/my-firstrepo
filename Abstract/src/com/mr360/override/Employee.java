package com.mr360.override;

public class Employee extends Person {
	int id;
	String cname;
	double sal;
	   Employee(String name,long mob,String email,int id,String cname,double sal)
	   {
		   super(name,mob,email);
		   this.id=id;
		   this.cname=cname;
		   this.sal=sal;
	   }
public void work()
{
	System.out.println("working....");
}
@Override
public void details()
{
	System.out.println("Employee name is:"+super.name);
	System.out.println("Mobile is:"+super.mob);
	System.out.println("Email is:"+super.email);
	System.out.println("Id is:"+this.id);
	System.out.println("Company name is:"+this.cname);
	System.out.println("Salary is:"+this.sal);
}
}

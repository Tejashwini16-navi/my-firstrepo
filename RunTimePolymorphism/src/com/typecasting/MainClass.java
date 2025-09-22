package com.typecasting;
import java.util.Scanner;
public class MainClass {

	public static void main(String[] args) {
		
    Scanner sc=new Scanner(System.in);
   System.out.println("enter an option:");
   System.out.println("1-student\n2-employee");
   int x=sc.nextInt();
   if(x==1)
   
	  takeObject(new Student("Teju","6:00"));
	  else
		  takeObject(new Employee("Rush","5:00"));
   sc.close();
	}



public static void takeObject(Person p)
{
	
	if(p instanceof Student)
	{
		Student s=(Student)p;
		s.studying();
	}else
	{
		Employee e=(Employee)p;
		e.working();
	}
	
}
}
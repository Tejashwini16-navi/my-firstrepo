package com.mr360.chaining;
import java.util.Scanner;
public class Employees {
	int id;
	String name;
	public Employees(int id, String name) {
		super();
		this.id = id;
		this.name = name;
	}
	
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("enter the nor of employees");
	int n=sc.nextInt();
	for(int i=1; i<=n;i++)
	{
		int id=1000+i;
		String name=sc.next();
		Employees e=new Employees(id,name);
		System.out.println(e.id);
		System.out.println(e.name);
		
	}
	sc.close();
}
}

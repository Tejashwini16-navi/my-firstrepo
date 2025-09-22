package com.rc.objectclass;

public class Pen {
	double price;

	public Pen(double price) {
		super();
		this.price = price;
	}
	@Override
	public String toString()
	{
		return "Pen price:"+this.price;		
	}
	@Override
	public boolean equals(Object o) //Object o=p1(new Pen(25.00);)
	{
	   	 if(o instanceof Pen)
	   	 {
	   		 Pen p=(Pen)o;
	   		 return this.price==p.price;
	   	 }
		return false;
	}
	public static void main(String[] args) {
		Pen p1=new Pen(25.00);
		Pen p2=new Pen(10.00);
		System.out.println(p1);
		System.out.println(p2);
		System.out.println(p1.equals(p1));
		System.out.println(p1.equals(new MainMobile()));
		System.out.println(p1.hashCode());
	}

}

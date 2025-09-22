package com.rc.objectclass;

public class Mobile {
 String brand;
 double price;
 String color;
 
     Mobile(String brand,double price,String color)
     {
    	 this.brand=brand;
    	 this.price=price;
    	 this.color=color;
     }
     
     public String toString()
     {
    	 System.out.println("Mobile brand is:"+this.brand);
    	 System.out.println("Mobile price is:"+this.price);
    	 System.out.println("Mobile color is:"+this.color);
    	 return "";
    	 
     }
}

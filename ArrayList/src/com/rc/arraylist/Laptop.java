package com.rc.arraylist;

public class Laptop extends Electronics{
String os;
 int size;
     Laptop( String brand,String color,String os,int size)
     {
    	 super(brand,color);
    	 this.os=os;
    	 this.size=size;
     }
     public void coding()
     {
    	 System.out.println("Laptop processing..");
     }
     
     @Override
     public void switchOn()
     {
    	 
     } public void switchOff() {
    	 
     }
}

package com.mr360.abstraction;

public class SmartPhone extends AudioPlayer implements Camera,MediaPlayer,VideoPlayer{
String pname;
double price;
     SmartPhone(String pname,double price)
     {
    	 this.pname=pname;
    	 this.price=price;
     }

    public void takePhoto()
     {
    	 System.out.println("Capturing photo...with-"+pname+ "-of price:"+price);
     }
   public void playMusic()
     {
    	 System.out.println("playing music...");
     }
  public void playVideo()
     {
    	System.out.println("playing video.."); 
     }
 
}

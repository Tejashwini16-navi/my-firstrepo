package com.recursivecoders.programming;
import java.util.Scanner;
public class Circle {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
    System.out.println("enter the radius");
    double radius=sc.nextDouble();
    double area=Math.PI*radius*radius; //Math.PI is more precise to 3.143
    double circum=2*Math.PI*radius;
    System.out.println("area is:"+area);
    System.out.println("circumference is:"+circum);
    sc.close();
    		
}
}

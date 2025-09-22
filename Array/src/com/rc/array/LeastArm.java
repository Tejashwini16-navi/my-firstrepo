package com.rc.array;

import java.util.Scanner;

public class LeastArm {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("enter the hour and minute:");
	int hr=sc.nextInt();
	int min=sc.nextInt();


	double hangle=hr*30+min*.5;
	double mangle=min*6;
	double angle=hangle-mangle;
	
	if(angle<0)
	angle=angle*-1;
	if (angle>180)
	angle=360-angle;
	
	System.out.println("least angle between the "+hr+":"+min+" is:" +angle);
	 

	sc.close();
}
}

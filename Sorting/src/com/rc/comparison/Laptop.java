package com.rc.comparison;

import java.util.Arrays;
import java.util.TreeSet;

public class Laptop {
public static void main(String[] args) {
	TreeSet<Double> laptops=new TreeSet<>();
	laptops.add(400.00);
	laptops.add(50.00);
	laptops.add(1000.00);
	laptops.add(50000.00);
	laptops.remove(400.0);
//	laptops.removeAll(laptops);
	 System.out.println(laptops.reversed()); //[50000.0, 1000.0, 50.0]
	 Arrays.asList(laptops);
	
	for(Object laptop:laptops) {
		System.out.println(laptop);
	}
	System.out.println("-----------------");
	
	TreeSet<String> lap=new TreeSet<>();
	lap.add("aaa");
	lap.add("abc");
	lap.add("bbc");
	System.out.println(lap.reversed());
	for(String laps:lap)
	{
		System.out.println(laps);
	}
	
}
}

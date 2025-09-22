package com.rc.comparison;

import java.util.HashSet;
import java.util.Iterator;

public class MainBike {
public static void main(String[] args) {
	
	HashSet<Bike> bikes=new HashSet<Bike>();
	bikes.add(new Bike("fz","blue",80000.00));
	bikes.add(new Bike("hero","black",70000.0));
	bikes.add(new Bike("Rx100","red",5600.0));
	bikes.add(new Bike("hero","black",70000.0));
	
	Iterator<Bike> itr=bikes.iterator();
	while(itr.hasNext()) {
		System.out.println(itr.next());
	}
}
}

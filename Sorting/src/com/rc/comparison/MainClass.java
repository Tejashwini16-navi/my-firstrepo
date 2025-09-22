package com.rc.comparison;

import java.util.ArrayList;
import java.util.Collections;

public class MainClass {
public static void main(String[] args) {
	
	ArrayList<Mobile> mobiles=new ArrayList<Mobile>();
	mobiles.add(new Mobile("vivo",15000.00,"blue"));
	mobiles.add(new Mobile("galaxy",3000.01,"black"));
	mobiles.add(new Mobile("iphone",63000.01,"grey"));
	
//	Collections.sort(mobiles);
	Collections.sort(mobiles,new SortByBrand());
	for(Mobile m:mobiles) {
		System.out.println(m);
	}
	
}
}

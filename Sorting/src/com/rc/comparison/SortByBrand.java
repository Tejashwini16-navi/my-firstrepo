package com.rc.comparison;

import java.util.Comparator;

public class SortByBrand implements Comparator<Mobile> {
	
	@Override
	public int compare(Mobile m1,Mobile m2) {
		
		return m1.brand.compareTo(m2.brand);
	}

}

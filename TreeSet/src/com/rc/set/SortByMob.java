package com.rc.set;

import java.util.Comparator;

public class SortByMob implements Comparator<Person> {

	@Override
	public int compare(Person o1, Person o2) {
	
		return o1.mob.compareTo(o2.mob);
	}
}

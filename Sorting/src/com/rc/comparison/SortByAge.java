package com.rc.comparison;

import java.util.Comparator;

public class SortByAge implements Comparator<Person>{

	public int compare(Person p1,Person p2) {
		return p1.age.compareTo(p2.age);
	}
}

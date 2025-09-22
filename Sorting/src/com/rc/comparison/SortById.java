package com.rc.comparison;

import java.util.Comparator;

public class SortById implements Comparator<Employee> {
	
	@Override
	public int compare(Employee e1,Employee e2) {
		return e1.id.compareTo(e2.id);
	}
}

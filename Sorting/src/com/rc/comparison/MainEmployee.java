package com.rc.comparison;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

public class MainEmployee {
public static void main(String[] args) {
	ArrayList<Employee> employeelist=new ArrayList<Employee>();
	employeelist.add(new Employee(123,"teju",60000.00));
	employeelist.add(new Employee(45,"kesha",90000.00));
	employeelist.add(new Employee(545,"rush",70000.00));
	
    Collections.sort(employeelist, new SortByName());
	
	Iterator<Employee> employee=employeelist.iterator();
	while(employee.hasNext()) {
		System.out.println(employee.next());
	}
}
}

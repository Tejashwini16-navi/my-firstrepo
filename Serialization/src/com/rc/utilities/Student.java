package com.rc.utilities;

import java.io.Serializable;

public class Student implements Serializable
{
	private static final long serialVersionUID=1;
	String sname;
	int sid;
	double sper;
	public Student(String sname, int sid, double sper) {
		super();
		this.sname = sname;
		this.sid = sid;
		this.sper = sper;
	}
	

}

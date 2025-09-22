package com.mr360.encaps;

public class Account {
	private String name;
	private double bal;
	public String getName()
	{
		return this.name;
	}
	public double getBal()
	{
		return this.bal;
	}
	public void setName(String name)
	{
		this.name=name;
	}
	public void setBal(double bal)
	{
		this.bal=this.bal+bal;
	}

}

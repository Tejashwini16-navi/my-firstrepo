package com.mr360.encaps;

public class User {
	private String name;
	private String email;
	public String getName()
	{
		return this.name;
	}
	public String getEmail()
	{
		return this.email;
	}
	public void setName(String name)
	{
		this.name=this.name+name;
	}
	public void setEmail(String email)
	{
		if(email.contains("@"))
		System.out.println("valid email");
//		this.email=this.email+email;
		else
			System.out.println("email should contain @");
	}

}

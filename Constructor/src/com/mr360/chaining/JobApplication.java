package com.mr360.chaining;

public class JobApplication {
	String name;
	long mob;
	String email;
	int pincode;
	String qualification;
	String skill;
	    JobApplication(String name,long mob,String email)
	    {
	    	this.name=name;
	    	this.mob=mob;
	    	this.email=email;
	    	
	    }
	    public JobApplication(String name, long mob, String email, String qualification) {
	        this(name, mob, email);
	        this.qualification = qualification;
	       
	    }

	    
	    public JobApplication(String name, long mob, String email, String qualification, String skill) {
	        this(name, mob, email, qualification);
	        this.skill = skill;
	       
	    }

	    
	    public JobApplication(String name, long mob, String email, String qualification, String skill, int pincode) {
	        this(name, mob, email, qualification, skill);
	        this.pincode = pincode;
	        
	    }

}

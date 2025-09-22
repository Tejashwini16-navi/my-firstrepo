package com.mr360.chaining;

public class MainJobApplication {

	public static void main(String[] args) {
		 JobApplication app = new JobApplication(
		            "Alice", 1234567890l, "alice@example.com", "B.Tech", "Java", 560001
		        );
		        
		     
		        System.out.println("--- Application Details ---");
		        System.out.println("Name: " + app.name);
		        System.out.println("Mobile: " + app.mob);
		        System.out.println("Email: " + app.email);
		        System.out.println("Qualification: " + app.qualification);
		        System.out.println("Skill: " + app.skill);
		        System.out.println("Pincode: " + app.pincode);

	}

}

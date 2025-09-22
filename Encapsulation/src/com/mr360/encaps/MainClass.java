package com.mr360.encaps;

public class MainClass {
public static void main(String[] args) {
	User u=new User();
	System.out.println(u.getName());
	 System.out.println( u.getEmail());
	u.setName("Teju");
	u.setEmail("user@gmail.com");

}
}

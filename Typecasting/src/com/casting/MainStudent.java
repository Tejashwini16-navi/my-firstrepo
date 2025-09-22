package com.casting;

public class MainStudent {

	public static void main(String[] args) {
		Person p=new Student();
		System.out.println(p.name);
		System.out.println(p.age);
		
		Student s=(Student)p;
		System.out.println(p.name);
		System.out.println(p.age);
		System.out.println(s.id);
		System.out.println(s.per);

	}

}

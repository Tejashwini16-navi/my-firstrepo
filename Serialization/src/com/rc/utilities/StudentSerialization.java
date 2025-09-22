package com.rc.utilities;

import java.io.FileOutputStream;
import java.io.ObjectOutputStream;
import java.util.Scanner;

public class StudentSerialization {
public static void main(String[] args) throws Exception {
	Scanner sc=new Scanner(System.in);
    System.out.println("enter student id");
    int sid=sc.nextInt();
    System.out.println("enter student name");
    String sname=sc.next();
    System.out.println("enter the percentage");
    double sper=sc.nextDouble();
    
    
     Student s1=new Student(sname,sid,sper);
     Student s2=new Student(sname,sid,sper);
     Student s3=new Student(sname,sid,sper);
     FileOutputStream fos=new FileOutputStream("C:\\Users\\DELL\\eclipse-workspace\\Serialization\\src\\com\\rc\\utilities\\Student.java");
     ObjectOutputStream oos=new ObjectOutputStream(fos);
     oos.writeObject(s1);
     oos.writeObject(s2);
     oos.writeObject(s3);
     System.out.println("object stored successfully");
     fos.close();
     oos.close();
     sc.close();
}
}

package com.rc.utilities;

import java.io.FileOutputStream;
import java.io.ObjectOutputStream;
import java.util.Scanner;

public class SerializationDemo {
public static void main(String[] args) throws Exception {
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter product Id");
	int productId=sc.nextInt();
	System.out.println("Enter productname");
	String productName=sc.next();
	System.out.println("Enter productprice");
	double productPrice=sc.nextDouble();
	System.out.println("Enter manufcaturername");
	String manufactureName=sc.next();
	Product products=new Product(productId,productName,productPrice,manufactureName);
	FileOutputStream fos=new FileOutputStream("C:\\Users\\DELL\\eclipse-workspace\\Serialization\\src\\com\\rc\\utilities\\Product.txt");
	ObjectOutputStream oos=new ObjectOutputStream(fos);
	oos.writeObject(products);
	oos.flush();
	oos.close();
	fos.flush();
	fos.close();
	sc.close();
	System.out.println("Object stored in the file successfully");
}
}

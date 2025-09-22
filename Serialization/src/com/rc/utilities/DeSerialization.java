package com.rc.utilities;

import java.io.FileInputStream;
import java.io.ObjectInputStream;

public class DeSerialization {
public static void main(String[] args) throws Exception {
	FileInputStream fis=new FileInputStream("C:\\Users\\DELL\\eclipse-workspace\\Serialization\\src\\com\\rc\\utilities\\Product.txt");
	ObjectInputStream ois=new ObjectInputStream(fis);
	Object obj=ois.readObject();
	Product pr=(Product)obj;
	System.out.println(pr.productId);
	System.out.println(pr.productName);
	System.out.println(pr.productPrice);
	System.out.println(pr.manufactureName);
	ois.close();
	fis.close();
	
}
}

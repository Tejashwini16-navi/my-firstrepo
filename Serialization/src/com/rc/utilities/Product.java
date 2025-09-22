package com.rc.utilities;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

public class Product implements Serializable {
	private static final long serialVersionUID=1;
    int productId;
    String productName;
    double productPrice;
    transient String manufactureName;
    String encrypt;
	public Product(int productId, String productName, double productPrice, String manufactureName) {
		this.productId = productId;
		this.productName = productName;
		this.productPrice = productPrice;
		this.manufactureName = manufactureName;
	}
    private void writeObject(ObjectOutputStream oos) throws Exception {
    	oos.defaultWriteObject();
    	encrypt=1234+manufactureName;
    	oos.writeObject(encrypt);
    	System.out.println("Encrypted password:"+encrypt);
    }
    private void readObject(ObjectInputStream ois) throws Exception, Exception {
    	ois.defaultReadObject();
    	String decrypt =(String)ois.readObject();
    	manufactureName =decrypt.substring(4);
    }
}

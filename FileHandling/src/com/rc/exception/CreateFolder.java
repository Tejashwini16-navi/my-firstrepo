package com.rc.exception;

import java.io.File;

public class CreateFolder {
public static void main(String[] args) throws Exception{
	File f=new File("C:\\Python");
	System.out.println(f.exists());
	f.mkdir();
	System.out.println(f.exists());
	f.delete();
	System.out.println(f.exists());
	System.out.println(f.getAbsolutePath());
	f.getTotalSpace();
	System.out.println(f.exists());
}
}

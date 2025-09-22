package com.rc.exception;

import java.io.FileInputStream;
import java.util.Properties;
public class MainI {
	public static void main(String[] args) {
		Properties pros=new Properties();
		try(FileInputStream fin=new FileInputStream("C:\\corejava\\dataconfig.properties"))
		{
			pros.load(fin);
			Object un=pros.get("username");
			Object pwd=pros.get("password");
			Object url=pros.get("url");
			System.out.println(un);
			System.out.println(pwd);
			System.out.println(url);
		}
		catch(Exception e) {
			System.out.println(e);
		}
	}

	}



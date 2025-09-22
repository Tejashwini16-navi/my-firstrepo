package com.rc.exception;
import java.io.*;
public class Vowels {
public static void main(String[] args) throws Exception{
	FileInputStream fin =new FileInputStream("C:\\Users\\DELL\\Desktop\\tmn\\palindrome.txt");
	FileOutputStream fout=new FileOutputStream("C:\\Users\\DELL\\Desktop\\tmn\\paindromecopy.txt");
	int x;
	while((x=fin.read())!=-1) {
		char ch=(char)x;
		if("AEIOUaeiou".indexOf(ch)!=-1) {
			System.out.println(ch);
			fout.write(ch);
		}
	}
	fout.flush();
	fin.close();
	fout.close();
}
}

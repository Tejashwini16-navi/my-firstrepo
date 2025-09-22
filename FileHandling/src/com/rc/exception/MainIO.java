package com.rc.exception;
import java.io.FileInputStream;
import java.io.FileOutputStream;
public class MainIO {
public static void main(String[] args)throws Exception {
	FileInputStream fin=new FileInputStream("C:\\Users\\DELL\\Desktop\\tmn\\html.txt");
	FileOutputStream fout=new FileOutputStream("C:\\Users\\DELL\\Desktop\\tmn\\htmlcopy.txt");
	 int x;
	 while((x=fin.read())!=-1)
	 {
		 System.out.print((char)x);
//		 Thread.sleep(1000);
		 fout.write(x);
	 }
	 fout.flush();
	 fin.close();
	 fout.close();
}
}

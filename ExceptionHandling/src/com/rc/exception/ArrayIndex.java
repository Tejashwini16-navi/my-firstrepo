package com.rc.exception;
import java.util.*;
//import java.lang.runtime.*;
public class ArrayIndex {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int [] ar= {34,56,78,54,23};
		System.out.println("enter the index to take the values");
		try {
			int index=sc.nextInt();
			System.out.println("user entered index value is:"+ar[index]);
			int q=ar[index]/index;
			System.out.println(q);
		}
		catch(InputMismatchException e)
		{
			System.out.println("your input must be int");
		}
		catch(ArrayIndexOutOfBoundsException e)
		{
			System.out.println("your index must between 0 and:"+(ar.length-1));
		}
		catch(Exception e) {
			System.out.println("Exception occured");
		}
		System.out.println("Thank you");
		sc.close();
	}
	

}

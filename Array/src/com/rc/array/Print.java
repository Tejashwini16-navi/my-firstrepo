package com.rc.array;

import java.util.Scanner;

public class Print {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the elements");
		int[] a1=new int[4];
		for(int i=1;i<a1.length;i++)
		{
			a1[i]=sc.nextInt();
		}
		
		int[] res=printArray(a1);
	}
	
	
	
	public static int[] printArray(int[] a1)
	{
		for(int i=1;i<a1.length;i++)
		{
			
		}
		return a1;
		
	}
}

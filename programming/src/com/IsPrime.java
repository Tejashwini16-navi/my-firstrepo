package com;
import java.util.Scanner;
public class IsPrime {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the number:");
		int n=sc.nextInt();
		int count=0;
		for(int i=1;i<=n;i++)
		{
			if(n%i==0)
			{
				count++;
				
			}
		}
	
	if (count==2)
	{
		System.out.println(n+":is a prime nor");
	}
		
		else {
			System.out.println(n+":is not prime nor");
		}
	sc.close();
			
}
	
}

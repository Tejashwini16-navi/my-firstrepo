package com.typecasting;
import java.util.Scanner;
public class MainBooking {

	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the option:");
		System.out.println("1-ola\n2-uber\n3-rapido");
		int n=sc.nextInt();
		if(n==1)
			takeObject(new Ola("Hubli","Bangalore"));
		else if(n==2)
			takeObject(new Uber("davanagere","Bangalore"));
		else
			takeObject(new Rapid("belagavi","bangalore"));
		sc.close();
			
	}
	public static void takeObject(BookingApp ba)
	{
		if(ba instanceof Ola)
		{
			Ola o=(Ola)ba;
			o.booking();
		}
		else if(ba instanceof Uber)
		{
			Uber u=(Uber)ba;
			u.booking();
		}
		else {
			Rapid r=(Rapid)ba;
			r.booking();
		}
	}

}

package com.rc.array;

import java.util.Arrays;

public class MainLaptop {
	public static void main(String[] args) {
		Laptop l1=new Laptop("lenovo",20000,"black");
		Laptop l2=new Laptop("hp",20000,"blue");
		Laptop l3=new Laptop("dell",20000,"grey");
		
		Laptop[] laptops= {l1,l2,l3};
		
		Laptop[] res=returnLapDetails(laptops);
		System.out.println(Arrays.toString(res));
		for(Laptop l:res)
		{
			System.out.println(l);
		}
	}
	
	
	public static Laptop[]returnLapDetails(Laptop[] laptops)
	{
		int Count=0;
		for(Laptop lap:laptops)
		{
			lap.price=lap.price*++Count;
		}
		return laptops;
	}
}

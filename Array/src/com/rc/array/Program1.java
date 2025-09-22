package com.rc.array;

public class Program1 {
	public static void main(String[] args) {
		Students s1 =new Students("Motu");
		Students s2 =new Students("Patlu");
		Students s3 =new Students("Tomy");
		Students[] datas= {s1,s2,s3};
	displayDatas(datas);
	}
	
	public static void displayDatas(Students[] datas)
	{
		for(Students s:datas)
		{
			System.out.println(s.name);
		}
	}
}

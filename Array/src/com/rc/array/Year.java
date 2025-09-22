package com.rc.array;
import java.util.*;
public class Year {
	static String getDayName(int dd,int mm,int yy) {
		String[] dname= {"sunday","monday","tuesday","wednesday","thursday","friday","saturday"};
		int[] month = {0,31,28,31,30,31,30,31,31,30,31,30,31};
		if(yy%400==0||yy%4==0&&yy%100!=0)
			month[2]=29;
		int y=yy-1;
		int days=y*365+y/400+y/4-y/100;
		for(int i=1;i<mm;i++) {
			days=days+month[i];
		}
		days=days+dd;
		return dname[days%7];
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the day");
		int dd=sc.nextInt();
		System.out.println("enter the month");
		int mm=sc.nextInt();
		System.out.println("enter the year");
		int yy=sc.nextInt();
		String dayName=getDayName( dd,mm, yy);
		System.out.println("Day name is:"+dayName);
		sc.close();
	}
	
	
	}


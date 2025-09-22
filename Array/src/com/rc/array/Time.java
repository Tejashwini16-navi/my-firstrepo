package com.rc.array;

public class Time {
	public static void main(String[] args) {
		String t1="8:00 am";
		String t2="6:00 pm";
		int m1=00;
		int m2=00;
		String s1[]=t1.split(" ");
		String s2[]=t2.split(" ");
		String[] st1=s1[0].split(":");
		String[] st2=s2[0].split(":");
		
		
		int h1=Integer.parseInt(st1[0]);
		int h2=Integer.parseInt(st2[0]);
		int t3=Integer.parseInt(st1[1]);
		int t4=Integer.parseInt(st2[1]);
		if(h1==12 && s1[1].equalsIgnoreCase("am"))
		   h1=0;
		 if(h2==12 && s2[1].equalsIgnoreCase("am"))
			 h2=0;
		 if(s1[1].equalsIgnoreCase("pm")&& h1!=12)
			 h1=h1+12;
		 if (s2[1].equalsIgnoreCase("pm") && h2!=12)
			 h2=h2+12;
		 
		 int time1=h1*60+m1;
		 int time2=h2*60+m2;
		 int diff=time1-time2;
		 if(diff<0)
			 diff=diff*-1;
		 int h=diff/60;
		 int m=diff%60;
		 System.out.println(h+":"+m);
		 
		 
	}
}


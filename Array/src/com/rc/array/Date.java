package com.rc.array;

public class Date {
int dd;
int mm;
int yy;
int[] month= {0,31,28,31,30,31,30,31,31,30,31,30,31};
public Date(int dd, int mm, int yy) {
	super();
	this.dd = dd;
	this.mm = mm;
	this.yy = yy;
	if(yy%400==0||yy%4==0&&yy%100!=0)
		month[2]=29;
}
   int noOfDays()
   {
   int y=yy-1;
   int days=y*365+y/400+y/4-y/100;
   for(int i=1;i<mm;i++)
   {
	   days=days+month[i];
	   
   }
   days=days+dd;
	   return days;
   }
   public static void main(String[] args) {
	Date dt1=new Date(9,9,2025);
	System.out.println(dt1.noOfDays());
	Date dt2=new Date(10,9,2025);
	System.out.println(dt2.noOfDays());
	int diff=dt2.noOfDays()-dt1.noOfDays();
	System.out.println(diff);
}
   
}
      
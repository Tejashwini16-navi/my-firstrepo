package com.rc.threading;

public class ArmsStrong {

	public static int power(int base,int exp) {
		int power=1;
		for(int i=1;i<=exp;i++) {
			power=power*base;
		}
		return power;
	}
	
	public static boolean isArmStrong(int num) {
		int sum=0;
		int temp=num;
		int digits=String.valueOf(num).length();
		while(temp!=0) {
			  int rem = temp%10;
		sum+=power(rem,digits);
		temp/=10;		
	}
	
	return sum == num;

}
	
}
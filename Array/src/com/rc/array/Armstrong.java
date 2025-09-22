package com.rc.array;

import java.util.Arrays;
import java.util.Scanner;

public class Armstrong {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	int[] n=new int[3];
	System.out.println("enter the elements");
	for(int i=0;i<n.length;i++) {
		n[i]=sc.nextInt();
	}
	int[] res=isArmStrong(n);
	System.out.println(Arrays.toString(res));
	sc.close();
}



public static int[] isArmStrong(int[] n) {

	int[] result = new int[n.length];	
	for (int i = 0; i < n.length; i++) {
        int num = n[i];
        int t = num;
        int sum = 0;

        while (num != 0) {
            int d = num % 10;
            sum =sum+ d * d * d;
            num /= 10;
        }
	if(sum==t) {
		System.out.println(t+":is armstrong number");
	result[i] = t;
	}
		else {
			System.out.println(t+":is not a armstrong number");
	result[i] = 0;
	}
}
	return result;
}
}

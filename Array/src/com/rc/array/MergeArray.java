package com.rc.array;

public class MergeArray {
public static void main(String[] args) {
	int[] arr= {2,4,6,8,9,7,3,5};
	int n=arr.length;
	int k = 1;
	k=k%n;
	int[] rotated=new int[n];
	
	for(int i=0;i<n;i++) {
		rotated[(i-k+n)%n] =arr[i];  //for left rotation [4 6 8 9 7 3 5 2]
//		 rotated[(i+k)%n]=arr[i]; //for right rotation [5 2 4 6 8 9 7 3]
		
	}
	
	System.out.println("array after left rotation by " +k+ ":");
	for(int num:rotated) {
		System.out.print(num+ " ");
	}
}
}

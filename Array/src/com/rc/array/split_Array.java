package com.rc.array;

import java.util.ArrayList;

public class split_Array {
	
	public static void printArray(int[] arr) {
		if(arr==null) {
			System.out.println("Array object is null");
		}
		int max_index=arr.length-1;
		if(max_index==-1) {
			System.out.print("[]");
		}
		else {
			System.out.print("[");
			for(int i=0;i<arr.length;i++) {
			   System.out.print(arr[i]);
			   if(i==max_index)
				   System.out.print("]");
			   else 
                System.out.print(",");
			}
		}
	}
	
	
  public static ArrayList<int[]> splitArray(int arr[],int ele){
	int split_array_1[]=new int[ele];
	int split_array_2[]=new int[arr.length-ele];
	for(int i=0;i<arr.length;i++)
	{
		if(i < split_array_1.length)
			split_array_1[i]=arr[i];
		else
			split_array_2[i-split_array_1.length] =arr[i];
	}
	ArrayList<int[]> alist=new ArrayList<int[]>();
	alist.add(split_array_1);
	alist.add(split_array_2);
	  return alist;
	  
  }
}

package com.rc.array;

import java.util.ArrayList;

public class Arr {
public static void main(String[] args) {
	int[] arr= {1,2,3,4,5,6,7,8,9,10};
	ArrayList<int[]> result=split_Array.splitArray(arr,4);
	for(int[] arrays:result)
	{
		split_Array.printArray(arrays);
		System.out.println();
	}
}
}

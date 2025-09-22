package com.rc.array;
import java.util.*;
public class Array {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int[] nums=new int[5];
	   System.out.println("enter the array elements");
	   for(int i=0;i<nums.length;i++)
	   {
		   nums[i]=sc.nextInt();
	   }
	   sc.close();
	   int[] res=takeArray(nums);
	   System.out.println(Arrays.toString(res));
	} 

	
	
	public static int[] takeArray(int[] nums)
	{
		for(int i=0;i<nums.length;i++)
		{
			nums[i]=nums[i]*10;
		}
		return nums;
	}
}

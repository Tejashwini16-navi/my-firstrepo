//package com.rc.exception;
//
//public class NestedTry {
//public static void main(String[] args) {
//
//	try {
//		System.out.println("OUTER TRY BLOCK");
//		try {
//		int result=10/0; //this will cause ArithmeticException
//		}catch(ArithmeticException e)
//			{
//				System.out.println("inner catch:"+e.getMessage());
//			}
//		String str=null;
//		System.out.println(str.length());//this will cause NullPointerException
//	}catch(NullPointerException e)
//		{
//		   System.out.println("outer catch:"+e.getMessage());
//		}
//		
//
//	
//}
//}

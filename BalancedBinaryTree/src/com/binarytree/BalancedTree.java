package com.binarytree;

public class BalancedTree 
{
	class Node{
		int data;
		Node left;
		Node right;
		  Node(int data)
		  {
			  this.data=data;
		  }
	}
	Node root;
	
	  boolean add(int data)
	{
     Node n=new Node(data);		  
	 if(root==null)
	 {
		 root=n;
		 return true;
	 }
	 
	 Node t=root;
	 while(true)
	 {
		 if(data<t.data)
		 {
			 if(t.left==null)
			 {
				 t.left=n;
				 return true;
			 }t=t.left;
		 
		 }else if(data>t.data)
		 {
			 if(t.right==null)
			 {
				 t.right=n;
				 return true;
			 }t=t.right;
		 }else return false;
			 
	 }
	 
}
	public  void display() {
		  System.out.print("InOrder:-  ");
		  inOrder(root);
		  System.out.print("\npreOrder:-  ");
		  preOrder(root);
		  System.out.print("\npostOrder:- ");
		  postOrder(root);
		  System.out.println();
	  }
	  
	private void inOrder(Node rt)
	  {
		 if(rt==null)
			 return;
		 inOrder(rt.left);
		 System.out.print(rt.data+" ");
		 inOrder(rt.right);
	  }
	private  void preOrder(Node rt)
	  {
		if(rt==null)
			return;
		  System.out.print(rt.data+" ");
		  preOrder(rt.left);
		  preOrder(rt.right);
	  }
	private  void postOrder(Node rt)
	  {
		if(rt==null)
			return;
		  postOrder(rt.left);
		  postOrder(rt.right);
		  System.out.print(rt.data+" ");
	  }
	public  int minValue()
	{
		Node rt=root;
		if(rt.left!=null)
		{
			rt=rt.left;
		}
		return rt.data;
	}

}

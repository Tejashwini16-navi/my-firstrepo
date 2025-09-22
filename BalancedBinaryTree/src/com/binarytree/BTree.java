package com.binarytree;

public class BTree 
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
				 }
				 t=t.left;
			 }else if(data>t.data)
			 {
				 if(t.right==null)
				 {
					 t.right=n;
					 return true;
				 }
				 t=t.right;
				 
			 }else return false;
		 }
	}
	
	void display()
	{
		System.out.print("InOrder:- ");
		inOrder(root);
		System.out.print("\nPreOrder:- ");
		preOrder(root);
		System.out.print("\nPostOrder:- ");
		postOrder(root);
	}
	void inOrder(Node rt)
	{
		if(rt==null)
			return;
		inOrder(rt.left);
		System.out.print(rt.data+" ");
		inOrder(rt.right);
	}
	void preOrder(Node rt)
	{
		if(rt==null)
			return;
		System.out.print(rt.data+" ");
		preOrder(rt.left);
		preOrder(rt.right);
	}
	void postOrder(Node rt)
	{
		if(rt==null)
			return;
		postOrder(rt.left);
		postOrder(rt.right);
		System.out.print(rt.data+" ");
	}
	

}

package linkedlist;

public class MyTree {
	class Node
	{
		int data;
		Node left;
		Node right;
		Node(int data)
		{
			this.data=data;
		}
	}
	Node root;
	
	void inOrder( Node rt)
	{
		if (rt==null)
			return;
		inOrder(rt.left);
		System.out.println(rt.data);
		inOrder(rt.right);
		
	}
 void printInOrder()
 {
	 System.out.println("In order:");
	 inOrder(root);
	 System.out.println();
 }
 
}

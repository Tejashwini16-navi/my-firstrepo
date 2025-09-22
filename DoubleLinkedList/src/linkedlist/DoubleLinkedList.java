package linkedlist;

public class DoubleLinkedList {
	class Node
	  {
		int data;
	    Node prev;
	    Node next;
	    Node(int data)
	  {
	 this.data=data;
	  }
	}
	Node head;
	void add(int data)
	{
	 if(head==null)
	  {
	 head=new Node(data);
	 return;
	  }

	Node temp=head;
	 while(temp.next!=null)
	  {
	 temp=temp.next;
	  }
	 Node n=new Node(data);
	 temp.next=n;
	 n.prev=temp;
	}
	void display()
	{
	 Node temp=head;
	 while(temp!=null)
	{
	System.out.print(temp.data);
	if(temp.next!=null);
	System.out.print("->");
	temp=temp.next;
	}
	}

}

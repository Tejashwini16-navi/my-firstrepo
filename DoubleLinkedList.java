class DoubleLinkedList
{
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
System.out.println(temp.data);
if(temp.next!=null);
System.out.println("->");
temp=temp.next;
}

}
}

}
class MainDoubleLinkedList
{
 public static void main(String[]args)
{
 DoubleLinkedList dl=new DoubleLinkedList();
 dl.add(28);
 dl.add(56);
 dl.add(18);
 dl.add(39);
}
}


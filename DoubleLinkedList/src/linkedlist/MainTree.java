package linkedlist;

public class MainTree {

	public static void main(String[] args) {
	MyTree mt=new MyTree();
	mt.root= mt.new Node(28);
	mt.root.left= mt.new Node(56);
	mt.root.right=mt.new Node(69);
	mt.root.left.left=mt.new Node(18);
	
	mt.printInOrder();
	
	

	}

}

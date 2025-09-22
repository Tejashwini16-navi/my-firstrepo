package com.binarytree;

public class MainBalancedTree {

	public static void main(String[] args) {
		BalancedTree bt=new BalancedTree();
		bt.add(15);
		bt.add(13);
		bt.add(12);
		bt.add(11);
		bt.add(45);
		bt.add(34);
		bt.add(55);
		bt.add(45);
		bt.display();
		System.out.println("minimum value is:"+bt.minValue());
//		System.out.println("height of nodes:"+bt.getHeight());

	}

}

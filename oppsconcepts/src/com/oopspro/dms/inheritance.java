package com.oopspro.dms;


class Parent  {
public  void imparent() {
	System.out.println("i'm a parent");
}

class child1 extends Parent{
	public  void imchild1() {
		System.out.println("i'm a child1");
}
	
class child2 extends Parent{
	public  void imchild2() {
		System.out.println("i'm a child2");
	}
}

class child3 extends Parent{
	public void imchild3() {
		System.out.println("i'm a child3");
	}
}


public class inheritance {

	public static void main(String[] args) {

		Parent p = new Parent();
		p.imparent();
		child1 c1 = new child1();
		c1.imchild1();
		child2 c2 = new child2();
		c2.imchild2();
		child3 c3 = new child3();
		c3.imchild3();
	}
}


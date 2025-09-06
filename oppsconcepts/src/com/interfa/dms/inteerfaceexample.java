package com.interfa.dms;

interface one{
	abstract void metone();
}

interface Two {
	
	abstract void mettwo();
}
class Three implements one , Two{
	@Override
	public void metone() {
		System.out.println("i'm method one");
	}
	@Override
	public void mettwo() {
		System.out.println("i'm from method two");
	}
	
	public void myownmethod() {
		System.out.println("i'm from my own method Three");
	}
}

public interface inteerfaceexample {
	public static void main(String[] args) {
		Three t = new Three();
		t.metone();
		t.mettwo();
		t.myownmethod();
		
	}
}

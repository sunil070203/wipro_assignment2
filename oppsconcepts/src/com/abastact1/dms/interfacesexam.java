package com.abastact1.dms;

class University{
	void option1() {
		System.out.println("clg is open , so professer works here");
	}
	void option2() {
		System.out.println("clg is closed , so professer choose to work somewhere");
	}
}
class professor{
	University u = new University();
	
	void profoption() {
		System.out.println("professor has 2 option: they are--->");
		u.option1();
		u.option2();
	}
}
public class interfacesexam {

	public static void main(String[] args) {
		professor p = new professor();
		p.profoption();
	}
}

package com.abastact1.dms;

import java.util.Scanner;

class MyOwnException extends Exception{
	public MyOwnException() {
		System.err.println("This exception is created by me");
	}
}

public class customExceptionex {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int age = sc.nextInt();
		
		try {
			if(age>20) {
				throw new MyOwnException();
			}
		} catch ( MyOwnException e) {
			System.err.println("We got our own Exception");
		}
	}
}

package com.abastact1.dms;

import java.util.Scanner;

public class exception {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		
		try {
			System.out.println("Enter your age : ");
			int age =sc.nextInt();
			if(age<=18) {
				throw new ArithmeticException("you are not allowed");
			}
			else {
				System.out.println("You are Allowed");
			}
			
		} catch (Exception e) {
			System.out.println(" the exception are : " + e.getClass());
			System.out.println("message : " + e.getMessage());
		}
		finally {
			System.out.println("finally got executed----->");
		}
	}

}

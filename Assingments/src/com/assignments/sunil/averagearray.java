package com.assignments.sunil;

import java.util.Scanner;

public class averagearray {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter N value : ");
		int n = sc.nextInt();
		int arr[] = new int[n];
		System.out.println("Enter the numbers : ");
		for(int i=0 ; i<arr.length; i++) {
			arr[i] =sc.nextInt();
		}
		
		
		int sum = 0;
		for(int i=0 ; i<arr.length; i++) {
			if(arr[i]<10) {
				arr[i]=arr[i]*2;
				
			}
			sum = sum+arr[i];
		}
		
		double avg = (double)sum/5;
		System.out.println("The Average is :::  " + avg);
		
	}

}

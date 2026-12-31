package com.java.demo;

import java.util.Scanner;

public class TwoNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter first number :");
		int firstnumber = sc.nextInt();
		System.out.println(firstnumber);
		
		System.out.println("Enter second number :");
		int secondnumber = sc.nextInt();
		System.out.println(secondnumber);
		
		int sum = firstnumber + secondnumber;
		System.out.println("sum="+sum);
		
		sc.close();
		
	}

}

package com.example;
import java.util.Scanner;

public class Conditional {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter your age:");
		int age = sc.nextInt();
//		int age = 20;
		if(age>=18) {
			System.out.println("eligible for voting");
		}
		else {
			System.out.println("not eligible for voting");
		}
	}

}

package com.example;

public class Pattern {

	public static void main(String[] args) {
//		plain text
		for(int i=1;i<=5;i++) {
		for(int j=1;j<=5;j++)
		{
				System.out.print("*");
	}
		System.out.println();	
	}
		
		//right triangle
		for(int i=0;i<=5;i++) {
			for(int j=0;j<=i;j++) {
				System.out.print("*");
			}
			System.out.println();
		}
}
}

package com.example;
import java.util.Scanner;
public class Grade {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
//		int mark = 75;
		System.out.println("enter your mark:");
		int mark = sc.nextInt();
		if(mark>=90) {
			System.out.println("A grade");
		}
		else if(mark>=80) {
			System.out.println("B grade");
			
		}
		else if(mark>=70) {
			System.out.println("c grade");
			
		}
		else {
			System.out.println("D grade");
			
		}
	}

}

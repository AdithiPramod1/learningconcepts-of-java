package com.java.demo;
import java.util.Scanner;

public class Input {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.print("enter age:");
		
		int age = sc.nextInt();
		sc.nextLine();
		System.out.print("enter name:");
		String name = sc.nextLine();
		
		System.out.println("age:"+age);
		System.out.println("name:"+name);
		sc.close();
		
	}

}

package com.example;

import java.util.Scanner;

public class RestuarantMenu {

	public static void main(String[] args) {

		        Scanner sc = new Scanner(System.in);

		        System.out.println("Enter menu choice:");
		        int menu = sc.nextInt();
		        
		        switch(menu){
				case 1 :System.out.println("dosa");
						System.out.println("price=50");
						break;
				case 2 :System.out.println("idli");
						System.out.println("price=30");
						break;
				case 3:System.out.println("meals");
						System.out.println("price=100");
					break;
				case 4 :System.out.println("fried rice");
						System.out.println("price=120");
					break;
				default:System.out.println("you enter a invalid choice");
					
		
			}    
		        sc.close();
	}

}

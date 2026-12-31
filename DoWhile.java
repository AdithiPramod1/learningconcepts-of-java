
package com.example;

import java.util.Scanner;

public class DoWhile {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int choice;

        do {
            System.out.println("1. View products");
            System.out.println("2. Buy products");
            System.out.println("3. Exit");

            System.out.println("Enter your choice:");
            choice = sc.nextInt();

            if (choice == 1) {
                System.out.println("Displaying products");
            }
            else if (choice == 2) {
                System.out.println("Buying products");
            }
            else if (choice == 3) {
                System.out.println("Thank you!");
            }
            else {
                System.out.println("Invalid choice");
            }

        } while (choice != 3);

        sc.close();
    }
}

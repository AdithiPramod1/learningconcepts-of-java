
package com.example;

import java.util.Scanner;

public class AtmWithdrawal {

    public static void main(String[] args) {

        int balance = 25000;

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the withdrawal amount:");
        int amount = sc.nextInt();

        if (amount > 0 && amount <= balance && amount % 100 == 0) {

            System.out.println("Withdrawal successful");

            balance = balance - amount;

            System.out.println("Remaining balance: " + balance);

        } else {

            System.out.println("Withdrawal not successful");

        }

        sc.close();
    }
}

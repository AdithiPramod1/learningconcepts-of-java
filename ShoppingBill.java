package com.java.demo;

public class ShoppingBill {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n1 = 50;
		int n2 = 50;
		int n3 = 50;
		int p1 = 10;
		int p2 = 10;
		int sum = n1+n2+n3+p1+p2;
		System.out.println(+sum);
		if(sum > 150) {
			System.out.println("applicable for discount");
		}
			else {
				System.out.println("no discount");
			}
		}

}

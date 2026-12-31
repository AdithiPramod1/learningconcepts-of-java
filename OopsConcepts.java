package com.java.demo;

class Animal{
	int eyes;
	String color;                           
	//method
	void eat() {
	System.out.println("animal is eating");
	}
}
public class OopsConcepts {

	public static void main(String[] args) {
		//ClassName OjectName = new ClassName();  ------>syntax  for crating objects
		
		Animal a1 = new Animal();
		a1.eat();
		a1.eyes=2;
		a1.color="brown";
		System.out.println("Eyes:"+a1.eyes);
		System.out.println("color:"+a1.color);
	}

}

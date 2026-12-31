package com.example;

public class GradeCalc {
static void calculateGrade(int marks) {
	if(marks >= 90) {
		System.out.println("Grade A");
	}
	else if(marks >= 75) {
		System.out.println("Grade B");
	}
	else if(marks >= 50) {
		System.out.println("Grade c");
	}
	else {
		System.out.println("fail");
	}
	
}


}

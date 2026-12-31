package com.example;

public class EgFunction {
	//no return no parameter
//		static void welcome()
//		{
//			System.out.println("welcome java");
//		}
//		
//		
//		public static void main(String[] args) {
//			welcome();
//			welcome();
//	}
	
	
	//with parameter
//	static void add(int a,int b) {
//		int result = a+b;
//		System.out.println(result);
//	}
//	public static void main(String[] args) {
//		add(10,20);
//	}
	
	
	
	//no parameter
//	static int getNumber() {
//		int a = 100;
//		return a;
//	}
//	public static void main(String[] args) {
//		int result = getNumber();
//		System.out.println("the result is"+result);
//	}
	
	//with parameter and return
	static int add(int a,int b){
	int result = a+b;
	return result;
	
	}
	public static void main(String[] args) {
		int sum=add(50,20);
		System.out.println("the sum is"+sum);
		
	}
}

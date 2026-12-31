package day3.java;
class Animal3{
	void run() {
		System.out.println("the animal is running");
	}
	void eat() {
	System.out.println("the animal is eating");
}
}
public class Program2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Animal3 jumbo = new Animal3();
		jumbo.run();
		
		Animal3 buzzo = new Animal3();
		buzzo.eat();
	}

}

package day3.java;

public class Eg {

		//method to display that animal is running
		public void run(String name)
		{
			System.out.println(name + "is running...");
	}
		//is eating
		public void eat(String name)
		{
			System.out.println(name + "is eating...");
	}
		
		
		public static void main(String[] args) {
			Eg jumbo = new Eg();
			jumbo.run("Jumbo");
			jumbo.eat("jumbo");
			
			Eg buzzo = new Eg();
			buzzo.run("buzzo");
			buzzo.eat("buzzo");
		}
}

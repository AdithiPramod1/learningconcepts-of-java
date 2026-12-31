package day3.java;

class Student{
	String name;
	int rollNo;
	String course;
	
	void displayDetails() {
		
		System.out.println("student name:"+name);
		System.out.println("student roll number:"+rollNo);
		System.out.println("student course:"+course);
		System.out.println();
		}
}
public class OopConcept {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Student s1 = new Student();
		s1.name = "Adithi";
		s1.rollNo = 19;
		s1.course = "Java";
		s1.displayDetails();
		
		Student s2 = new Student();
		s2.name = "Neethu";
		s2.rollNo = 34;
		s2.course = "python";
		s2.displayDetails();
		
		Student s3 = new Student();
		s3.name = "Aami";
		s3.rollNo = 29;
		s3.course = "C";
		s3.displayDetails();
		
		Student s4 = new Student();
		s4.name = "Neenu";
		s4.rollNo = 24;
		s4.course = "DBMS";
		s2.displayDetails();
	}

}

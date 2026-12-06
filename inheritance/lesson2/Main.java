class Person{
	String name;
	int age;

	public Person(String name, int age){
		this.name = name;
		this.age = age;
	}

	void personDetails(){
		System.out.println("Name: " + name);
		System.out.println("Age: " + age);
	}
}

class Student extends Person{
	String course;

	public Student(String name, int age, String course){
		super(name, age);
		this.course = course;

	}

	void studentDetails(){
		personDetails();
		System.out.println("Course: " + course);
	}
}

class Undergraduate extends Student{
	int yearOfStudy;

	public Undergraduate(String name, int age, String course, int yearOfStudy){
		super(name,age,course);
		this.yearOfStudy = yearOfStudy;
	}

	void undergraduateDetails(){
		studentDetails();
		System.out.println("Year of Study: " + yearOfStudy);
	}
}

public class Main{
	public static void main(String args[]){
		Student student = new Student(
			"Silvanos Mutuku",
			25,
			"Mathematics and Computer science"
		);
		Undergraduate undergraduate = new Undergraduate(
			"Silvanos Mutuku",
			25,
			"Mathematics and Computer Science",
			2
		);

		System.out.println("=============================");
		student.studentDetails();
		System.out.println();
		undergraduate.undergraduateDetails();
		System.out.println("=============================");
	}
}

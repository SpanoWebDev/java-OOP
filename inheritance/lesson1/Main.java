class Person{
	String name;
	int age;

	public Person(String name, int age){
		this.name = name;
		this.age = age;
	}

	void displayPerson(){
		System.out.println("Name: " + name);
		System.out.println("Age: " + age);
	}
}

class Student extends Person {
	String course;

	public Student(String name, int age, String course){
		super(name, age);
		this.course = course;
	}

	void displayStudent(){
		System.out.println("Course: " + course);
	}
}

class Teacher extends Person{
	String subject;

	public Teacher(String name, int age, String subject){
		super(name,age);
		this.subject = subject;
	}

	void displayTeacher(){
		System.out.println("Subject: " + subject);
	}
}

public class Main{
	public static void main(String args[]){
		Student student = new Student(
			"Silvanos Mutuku",
			25,
			"Mathematics and Computer science"
		);
		Teacher teacher = new Teacher(
			"Doctor Irene",
			50,
			"Object Oriented Programming"
		);


		student.displayPerson();
		student.displayStudent();
		System.out.println();
		teacher.displayPerson();
		teacher.displayTeacher();

	}
}

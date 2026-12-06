class School{
	String name;
	String course;
	int yearOfStudy;

	public School(String name, String course, int yearOfStudy){
		this.name = name;
		this.course = course;
		this.yearOfStudy = yearOfStudy;
	}

	public School(){
		name = "Unknown";
		course = "Undeclared";
		yearOfStudy = 1;
	}
	
	public School(String name, String course){
		this.name = name;
		this.course = course;
		yearOfStudy = 1;
	}

	void introduce(){
		System.out.println("Hi, I am " + name + " studying " + course + " in year " + yearOfStudy);
	}

	public static void main(String args[]){
		School student1 = new School("Silvanos Mutuku", "Mathematics and Computer Science", 2);
		School student2 = new School("Jame mwangi", "Computer Science", 2);
		School student3 = new School();
		School student4 = new School("Daniel Karanja", "Acturial Science");

		student1.introduce();
		student2.introduce();
		student3.introduce();
		student4.introduce();
	}
}

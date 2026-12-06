/*Task: Create a Book class.

Your class should have:
1. A title variable of type String.
2. An author variable of type String.
3. A price variable of type double.
4. A method called displayDetails() that displays all three values.
5. Create two different book objects and give them different details.*/


public class Book{
	String title;
	String author;
	double price;

	void displayDetails(){
		System.out.println("Title: " + title);
		System.out.println("Author: " + author);
		System.out.printf("Price: " + price); 
	}

	public static void main(String args[]){
		Book book1 = new Book();
		Book book2 = new Book();

		book1.title = "Java learning";
		book1.author = "Silvanos Mutuku";
		book1.price = 2999;

		book2.title = "Object Oriented Programing";
		book2.author = "Silvanos Mutuku";
		book2.price = 3499;

		System.out.println("====================");
		book1.displayDetails();
		System.out.println();
		book2.displayDetails();
		System.out.println("====================");
/*
		System.out.printf("Title: %s%n",book1.title);
		System.out.printf("Author: %s%n",book1.author);
		System.out.printf("Price: %.2f%n",book1.price); */
	}
}

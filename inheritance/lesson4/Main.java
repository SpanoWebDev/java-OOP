/*Requirements:
1. Create a parent class called Animal.
2. Add a method makeSound() that prints Animals make different sounds.
3. Create a child class Dog that extends Animal.
4. Override makeSound() to print Dogs bark.
5. Create another child class Cat that extends Animal.
6. Override makeSound() to print Cats meow.
7. In main(), create objects of Dog and Cat and call their makeSound() methods.*/

class Animal{
	void makeSound(){
		System.out.println("Animal makes different sounds");
	}
}

class Dog extends Animal{
	@Override
	void makeSound(){
		System.out.println("Dog barks");
	}
}

class Cat extends Animal{
	@Override
	void makeSound(){
		System.out.println("Cat meows");
	}
}

public class Main{
	public static void main(String args[]){
		Dog dog = new Dog();
		Cat cat = new Cat();

		dog.makeSound();
		cat.makeSound();
	}
}

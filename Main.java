
class Animal{
	void makeSound(){
		System.out.println("Animal makes a sound");
	}
}

class Dog extends Animal{
	@Override
	void makeSound(){
		System.out.println("barks");
	}
}

class Cat extends Animal{
	@Override
	void makeSound(){
		System.out.println("Meow");	
	}
}

public class Main{
	public static void main(String args[]){
		Animal animal1 = new Dog();
		Animal animal2 = new Cat();

		animal1.makeSound();
		animal2.makeSound();
	}
}

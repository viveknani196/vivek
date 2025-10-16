//Method Overriding
//Create class Animal with method sound() printing a generic message.
//Derive class Cat overriding sound() to print "Meow".
//Test both methods.


package oopstask;

public class animal {
	    public void sound() {
	        System.out.println("Animal makes a sound");
	    }
	}
	class Cat extends animal {
	    public void sound() {
	        System.out.println("Meow");
	    }
	    public static void main(String[] args) {
	        animal Animal = new animal();  // Animal reference to Animal object
	        Cat cat = new Cat();                  // Cat reference to Cat object
	        Animal.sound();  // Output: Animal makes a sound
	        cat.sound();            // Output: Meow
	    }
	}
//
//Problem:
//What will this code print?
//class Animal {
//    public void speak() {
//        System.out.println("Animal speaks");
//    }
//}
//
//class Dog extends Animal {
//    public void speak() {
//        System.out.println("Dog barks");
//    }
//}
//
//public class TestInheritance {
//    public static void main(String[] args) {
//        Animal a = new Dog();
//        a.speak();
//    }
//}
//Hint:
//•	Even though the reference is of type Animal, the object is of type Dog.
//•	Java chooses the method implementation based on the object, not the reference.
package examtasks;
	class Animal {
	    public void speak() {
	        System.out.println("Animal speaks");
	    }
	}

	class Dog extends Animal {
	    public void speak() {
	        System.out.println("Dog barks");
	    }
	}

	public class snippet6 {
	    public static void main(String[] args) {
	        Dog a = new Dog();
	        a.speak();
	    }
	}



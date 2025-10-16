//Problem 4 – Access Modifier Issue in OOP
//Problem:
//The following code tries to print a person’s age but it throws a compilation error. Find what’s missing.
//class Person {
//    private int age;
//    public Person(int age) {
//        this.age = age;
//    }
//}
//
//public class TestPerson {
//    public static void main(String[] args) {
//        Person p = new Person(25);
//        System.out.println(p.age);
//    }
//}
//Hint:
//•	age is declared private, so it cannot be accessed outside the class.
//•	Use a getter method to access private fields.

package examtasks;
	  class Person {
		    private int age;

		    public Person(int age) {
		        this.age = age;
		    }

		    public int getAge() {
		        return age;
		    }
		}

		public class snippet4 {
		    public static void main(String[] args) {
		        Person p = new Person(25);
		        System.out.println(p.getAge()); 
		    }
		  }


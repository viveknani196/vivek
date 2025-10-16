//Problem:
//The code tries to create a Student object but it throws an error. Find the missing part.
//class Student {
//    String name;
//
//    Student(String n) {
//        name = n;
//    }
//}
//
//public class TestStudent {
//    public static void main(String[] args) {
//        Student s = new Student();
//        System.out.println(s.name);
//    }
//}
//Hint:
//•	The constructor requires a parameter, but none is provided.
//•	Supply the correct argument when creating the object.


package examtasks;
	class Student {
	    String name;

	    Student(String n) {
	        name = n;
	    }
	}

	public class snippet9 {
	    public static void main(String[] args) {
	        Student s = new Student("Alice");
	        System.out.println(s.name);        
	    }
	}



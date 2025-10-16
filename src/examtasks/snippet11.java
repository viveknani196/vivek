//Problem:
//The following code should check if two strings are equal but always prints “Not Equal.” Find the mistake.
//public class StringTest {
//    public static void main(String[] args) {
//        String s1 = "Java";
//        String s2 = "Java";
//        
//        if (s1 == s2) {
//            System.out.println("Equal");
//        } else {
//            System.out.println("Not Equal");
//        }
//    }
//}
//Hint:
//•	== checks for reference equality, not content equality.
//•	Use a method that compares the contents of the strings.
package examtasks;

public class snippet11 {
	    public static void main(String[] args) {
	        String s1 = "Java";
	        String s2 = "Java";
	        
	        if (s1.equals(s2)) {
	            System.out.println("Equal");
	        } else {
	            System.out.println("Not Equal");
	        }
	    }
	}


//Problem:
//The following code tries to handle exceptions but gives a compile error. Find what’s wrong.
//public class ExceptionExample {
//    public static void main(String[] args) {
//        try {
//            int a = 5 / 0;
//        } catch (IOException e) {
//            System.out.println("IO error");
//        }
//    }
//

//Hint:
//•	Division by zero throws an ArithmeticException, not IOException.
//•	The catch block must handle the correct exception type.

package examtasks;
public class snippet10 {
	    public static void main(String[] args) {
	        try {
	            int a = 5 / 0;
	        } catch (ArithmeticException e) {
	            System.out.println("Arithmetic error: " + e.getMessage());
	        }
	    }
	}


//Problem 3 – Exception Not Handled
//Problem:
//The code tries to divide by zero and access an array index out of bounds. But it only handles one exception and crashes when run. Find what’s missing.
//public class MultiException {
//    public static void main(String[] args) {
//        try {
//            int a = 10 / 0;
//            int[] arr = new int[5];
//            arr[10] = 50;
//        } catch (ArithmeticException e) {
//            System.out.println("Divide by zero error");
//        }
//    }
//}
//Hint:
//•	Only ArithmeticException is caught.
//•	Other exceptions must be handled in separate catch blocks.

package examtasks;
public class snippet3 {
	public static void main(String[] args) {
		        try {
		            int a = 10 / 0;              
		            int[] arr = new int[5];
		            arr[10] = 50;               
		        } catch (ArithmeticException e) {
		            System.out.println("Divide by zero error");
		        } catch (ArrayIndexOutOfBoundsException e) {
		            System.out.println("Array index out of bounds");
		        }
		    }
		}

	



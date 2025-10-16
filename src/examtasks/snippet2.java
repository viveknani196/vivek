//Problem 2 – Non-static Method Called from Static Context
//Problem:
//This code should add two numbers and print the result. But it gives a compile-time error. Find what’s missing.
//class Calculator {
//    public int add(int a, int b) {
//        return a + b;
//    }
//}
//
//public class CalculatorTest {
//    public static void main(String[] args) {
//        int result = add(5, 10);
//        System.out.println(result);
//    }
//}
//Hint:
//•	The method add() is non-static, but it's being called from a static method.
//•	Either make the method static or create an object
//

package examtasks;

class calculator{
    public static int add(int a, int b) { //static
        return a + b;
    }
}

public class snippet2 {
    public static void main(String[] args) {
    	calculator calc =new calculator();  //object
        int result =calc.add(5, 10);
        System.out.println(result);
    }	
}

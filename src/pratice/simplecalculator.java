package pratice;
import java.util.Scanner;
public class simplecalculator {
public static void main(String[] args) {
//	 Scanner scanner = new Scanner(System.in);
//   System.out.print("Enter the first number: ");
//   int num1 = scanner.nextInt();
//   System.out.print("Enter the second number: ");
//	 int num2 = scanner.nextInt();
//	 System.out.print("Enter operator (+, -, *, /, %): ");
//	 char operator = scanner.next().charAt(0);
	int num1=20;
	int num2=10;
	char operator='+';

	        int result;
        switch (operator) {
	            case '+':
	                result = num1 + num2;
	                System.out.println("Result: " + result);
	                break;
	            case '-':
	                result = num1 - num2;
	                System.out.println("Result: " + result);
	                break;
	            case '*':
	                result = num1 * num2;
	                System.out.println("Result: " + result);
	                break;
	            case '/':
	                if (num2 != 0) {
	                    result = num1 / num2;
	                    System.out.println("Result: " + result);
	                } else {
	                    System.out.println("Cannot divide by zero!");
	                }
	               break;
	            case '%':
	                result = num1 % num2;
	                System.out.println("Result: " + result);
	         break;
        default:
	               
	     System.out.println("Invalid operator: Please use +, -, *, /");
	        }

	      
	    }
	
}




package pratice;
import java.util.Scanner;
public class maniplucation {

	    public static void main(String[] args) {
//	        Scanner scanner = new Scanner(System.in);
// 	        System.out.print("Enter a 4-digit number: ");
//	        int number = scanner.nextInt(); 
            int number=2345;
	        if (number >= 1000 && number <= 9999) {
	            
	            int first = number / 1000;                 
	            int second = (number / 100) % 10;          
	            int third = (number / 10) % 10;            
	            int last = number % 10;                    
	            int sum = first + last;
	            int diff = third - second; 
	            int result = sum * diff;
                 System.out.println("Result: " + result);
	        } 
	        else {
	            System.out.println("Please enter a valid 4-digit number.");
	        }

	    }
	}

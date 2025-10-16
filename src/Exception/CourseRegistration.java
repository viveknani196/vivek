package Exception;
 
import java.util.Scanner;
 
class InvalidEmailException extends Exception{
	public InvalidEmailException(String message) {
		super(message);
	}
}
 
class CourseNotFoundException extends Exception{
	public CourseNotFoundException(String message) {
		super(message);
	}
}       
class InsufficientPaymentException extends Exception{
	public InsufficientPaymentException(String message) {
		super(message);
	}
}
class UnderAgeException extends Exception{
	public UnderAgeException(String message) {
		super(message);
	}
}
 
public class CourseRegistration {
 
	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		String name="veeraswamy";
		String email="swamy.veera@gmail.com";
		int age=21;
		int c=0;
		  
		int java=5000,python=4500,webdevelopment=4000;
		String course[]=new String[] {"java","python","web development"};
		
	try {
		
			if(name.isEmpty() || email.isEmpty() || name.equals(" ")) {
			throw new IllegalArgumentException(" name or email cannot be empty ");
		}
		else if(email.contains("@") && email.contains(".com") && !email.contains("@.com") && !email.contains("@.")
				&& !email.contains("@ .com")) {
			
			if(age>=18) {
		System.out.println("Enter the course name:");
		String scourse=sc.nextLine();
		
		try {
		for(int i=0;i<course.length;i++) {
			if(!course[i].equalsIgnoreCase(scourse)) {//(course[i]!=scourse)
				c++;	//1,2,3
			}
			else {
				System.out.println("choosed the course:  "+course[i]);
			}
			if(c==3) {
				throw new CourseNotFoundException("Selected course not found");
			}
		}
		if(scourse.equalsIgnoreCase("java") ) {
			System.out.println("Course fee: "+java);
		}
		else if(scourse.equalsIgnoreCase("python") ) {
			System.out.println("Course fee: "+python);
		}
		else if(scourse.equalsIgnoreCase("web development") ) {
			System.out.println("Course fee: "+webdevelopment);
		}
		System.out.println("pay the amount");
		int amount=sc.nextInt();
		if(scourse.equalsIgnoreCase("java")) {
			if(amount==java) {
				System.out.println("Regestration successfull !");
				System.out.println("Student name: "+name);
				System.out.println("Student email: "+email);
				System.out.println("Student age: "+age);
				System.out.println("Thankyou for regestering the course: "+scourse);
			}
			else {
				throw new InsufficientPaymentException("insufficient amount");
			}
		}
		if(scourse.equalsIgnoreCase("python")) {
			if(amount==python) {
				System.out.println("Regestration successfull !");
				System.out.println("Student name: "+name);
				System.out.println("Student email: "+email);
				System.out.println("Student age: "+age);
				System.out.println("Thankyou for regestering the course: "+scourse);
			}
			else {
				throw new InsufficientPaymentException("insufficient amount");
			}
		}
		if(scourse.equalsIgnoreCase("web development")) {
			if(amount==webdevelopment) {
				System.out.println("Regestration successfull !");
				System.out.println("Student name: "+name);
				System.out.println("Student email: "+email);
				System.out.println("Student age: "+age);
				System.out.println("Thankyou for regestering the course: "+scourse);
			}
			else {
				throw new InsufficientPaymentException("insufficient amount");
			}
		}
		}  
		catch(Exception e) {
			e.printStackTrace();
		}
	  }
		
		else {
			throw new UnderAgeException("under age for course");
		}
	  }
		else {
			throw new InvalidEmailException("please enter the valid email");
		}
	}
	catch(Exception e) {
		e.printStackTrace();
	}
  }
}
 
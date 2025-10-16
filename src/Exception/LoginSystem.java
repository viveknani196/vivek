package Exception;

import java.util.Scanner;
class IllegalArgumentException extends Exception{
	public IllegalArgumentException(String message) {
		super(message);
	}
}
class LoginFailedException extends Exception{
	public LoginFailedException(String message) {
		super(message);
	}
}
 
class UsernameInvalidException extends Exception{
	public UsernameInvalidException(String message) {
		super(message);
	}
}
class InvalidpasswordException extends Exception{
	public InvalidpasswordException(String message) {
		super(message);
	}
}
public class LoginSystem {
	static final String username="admin";
	static final String password="admin123";
	public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	int count=0,length=0;
	int maxattement=3;
	try {
		for(int i=0;i<username.length();i++) {
			if(username.charAt(i)>='A'&&username.charAt(i)<='Z' || username.charAt(i)>='a' && username.charAt(i)<='z') {
				length++;
			}
		}
     if(length==username.length()) {
    	 if(password.length()>7) {
    		
	while(count<maxattement) {
	try {
		System.out.println("enter the user name: ");
		String name=sc.nextLine();
		System.out.println("enter the password:");
		String pass=sc.nextLine();
		
		if(name.equals(username) && pass.equals(password)) {
			System.out.println("login sucessfull");
			break;
			
		}
		else if(name.isEmpty() || pass.isEmpty()) {
			throw new IllegalArgumentException("Error: Username or password cannot be empty.");
		}
		
		else {
			count++;
			System.out.println("attempted are: "+count);
			throw new LoginFailedException("incorrect username or password");	
		}
	}
	catch(Exception e) {
		System.out.println(e.getMessage());
	}
			
	
	if(count==maxattement) {
		System.out.println("atempts close"+ count);
	}
		}
    	 }
	else {
		throw new InvalidpasswordException("password must contain 8 characters");
	}
    	
 
}
else {
	throw new UsernameInvalidException("invaldnameexception");
}
	}
	
	catch(Exception e) {
		System.out.println(e.getMessage());
	}	
}
}
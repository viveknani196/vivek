package Exception;
 import java.util.Scanner;
 
class InvalidPinException extends Exception{
	public InvalidPinException(String message) {
		super(message);
	}
}
	class InvalidAmountException extends Exception{
		public InvalidAmountException(String message) {
			super(message);
		}
	}
		class InsufficientBalanceException  extends Exception{
			public InsufficientBalanceException (String message) {
				super(message);
			}
		}
			class MinimumBalanceException  extends Exception{
				public MinimumBalanceException (String message) {
					super(message);
				}
			}
			

public class ATM {
	static final String pin="0958";
	static  double balance=5000;
	static final double minbalance =1000;
 
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int count=0;
		try {
			if(pin.length()==4) {
				for(int i=0;i<pin.length();i++) {
					if(pin.charAt(i)>='0' && pin.charAt(i)<='9') {
						count++;
					}
					
				}
				if(count==pin.length()) {
			System.out.println("enter the atm pin:");
			String upin=sc.nextLine();
			if(!upin.equals(pin)) {
				throw new InvalidPinException("incorrect pin !");	
			}
			System.out.println("enter the amount");
			double amount=sc.nextDouble();
			if(amount<=0) {
				throw new  InvalidAmountException("invalid amount");
			}
			else if(amount>balance) {
				throw new InsufficientBalanceException ("insufficient balance");
			}
			else if(balance-amount <minbalance) {
				throw new MinimumBalanceException("must maintain minbalnce=1000");
			}
			else {
				balance=balance-amount;
				System.out.println("Withdrawal successful.");
				System.out.println("avaliable balance is: "+balance);	
			}	
		}
			}
			else {
				throw new InvalidPinException("Pin must be 4 digits");
			}
		}
	
		catch(Exception e) {
			System.out.println(e.getMessage());
		}
		finally {
			System.out.println("Thank you for using the ATM.");
		}
	}
}	
 
 
 
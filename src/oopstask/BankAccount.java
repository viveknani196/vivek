//6. Encapsulation with Getters and Setters
//Design class BankAccount with private attributes accountNumber and balance.
//Provide getters and setters, and a method deposit() to add money if the amount is positive.
package oopstask;

public class BankAccount {
	 private int accountNumber;
	    private int balance;
		public int getAccountNumber() {
			return accountNumber;
		}
		public int getBalance() {
			return balance;
	}
		public void setAccountNumber(int accountNumber) {
			this.accountNumber = accountNumber;
	    }
		public void setBalance(int balance) {
			this.balance = balance;
	}
		
	    public void deposit(int amount) { //method for deposit money
	        if (amount > 0) {
	            balance += amount;
	            System.out.println("Deposited: " + amount);
	        }
	    }
//	    public int getAccountNumber() {
//			return accountNumber;
//		}
//		public void setAccountNumber(int accountNumber) {
//			this.accountNumber = accountNumber;
//		}
//		public int getBalance() {
//			return balance;
//		}
//		public void setBalance(int balance) {
//			this.balance = balance;
//		}
		public void displayDetails() {
	        System.out.println("Account Number: " + accountNumber);
	        System.out.println("Current Balance: " + balance);
	    }
	    public static void main(String[] args) {
	        BankAccount account = new BankAccount();
	        account.setAccountNumber(345682899);
	        account.setBalance(1000);
	 
	        account.deposit(500);   // Valid
	        account.deposit(-200);  // Invalid
	 
	        account.displayDetails();
	    }
}

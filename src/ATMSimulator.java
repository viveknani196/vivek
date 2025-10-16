import java.util.Scanner;

public class ATMSimulator {
	
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int balance = 10000;
        int choice;

        System.out.println("Welcome to the ATM!");

        while (true) {
            System.out.println("\n1. Check Balance");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("Your current balance is: ₹" + balance);
                    break;

                case 2:
                    System.out.print("Enter deposit amount: ");
                    int deposit = scanner.nextInt();
                    if (deposit > 0) {
                        balance += deposit;
                        System.out.println("Deposit successful! New Balance: ₹" + balance);
                    } else {
                        System.out.println("Invalid deposit amount. Please enter a positive number.");
                    }
                    break;

                case 3:
                    System.out.print("Enter withdrawal amount: ");
                    int withdraw = scanner.nextInt();
                    if (withdraw > 0) {
                        if (withdraw <= balance) {
                            balance -= withdraw;
                            System.out.println("Withdrawal successful! New Balance: ₹" + balance);
                        } else {
                            System.out.println("Insufficient balance. Transaction denied.");
                        }
                    } else {
                        System.out.println("Invalid withdrawal amount. Please enter a positive number.");
                    }
                    break;

                case 4:
                    System.out.println("Thank you for using our ATM. Goodbye!");
                    scanner.close();
                    return;

                default:
                    System.out.println("Invalid choice. Please select an option from 1 to 4.");
            }
        }
    }
}
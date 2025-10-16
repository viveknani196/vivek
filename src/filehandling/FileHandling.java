package filehandling;
import java.io.File;
import java.io.IOException;
import java.util.Scanner;
// Custom Exception: Invalid PIN
class InvalidPinException extends Exception {
    public InvalidPinException(String message) {
        super(message);
    }
}

// Custom Exception: Invalid Amount
class InvalidAmountException extends Exception {
    public InvalidAmountException(String message) {
        super(message);
    }
}

// Custom Exception: Insufficient Balance
class InsufficientBalanceException extends Exception {
    public InsufficientBalanceException(String message) {
        super(message);
    }
}

public class FileHandling {

    static final int pin = 1234;
    static double balance = 5000;

    public static void main(String[] args) throws IOException {
        // File creation
        File f = new File("C:\\file handlig.txt\\kvs.txt"); // use a valid path
        if (f.createNewFile()) {
            System.out.println("File created: " + f.getName());
        } else {
            System.out.println("File already exists.");
        }

        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter the ATM PIN: ");
            int upin = sc.nextInt();
            if (upin != pin) {
                throw new InvalidPinException("Incorrect PIN!");
            }

            System.out.print("Enter the amount to withdraw: ");
            double withdrawAmount = sc.nextDouble();
            if (withdrawAmount <= 0) {
                throw new InvalidAmountException("Invalid amount entered.");
            } else if (withdrawAmount > balance) {
                throw new InsufficientBalanceException("Insufficient balance.");
            } else {
                balance -= withdrawAmount;
                System.out.println("Transaction successful. Available balance: " + balance);
            }

        } catch (InvalidPinException | InvalidAmountException | InsufficientBalanceException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

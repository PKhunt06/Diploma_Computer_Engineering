// P-7-B Write a program in Java to develop Banking Application in which user deposits the amount Rs 25000 and 
//       then start withdrawing of Rs 20000, Rs 4000 and it throws exception "Not Sufficient Fund" when user withdraws Rs. 2000 there after.

import java.util.Scanner;
import java.text.DecimalFormat;

class InsufficientFundsException extends Exception {
    public InsufficientFundsException(String message) {
        super(message);
    }
}

class BankAccount {
    private double balance;
    private static final DecimalFormat df = new DecimalFormat("0.00");

    public BankAccount(double initialBalance) {
        if (initialBalance < 0) {
            throw new IllegalArgumentException("Initial deposit must be non-negative.");
        }
        this.balance = initialBalance;
    }

    public void deposit(double amount) {
        if (amount < 0) {
            System.out.println("Deposit amount must be positive.");
        } else {
            balance += amount;
            System.out.println("Deposited: Rs " + df.format(amount));
            System.out.println("Current Balance: Rs " + df.format(balance));
        }
    }

    public void withdraw(double amount) throws InsufficientFundsException {
        if (amount < 0) {
            System.out.println("Withdrawal amount must be positive.");
        } else if (amount > balance) {
            throw new InsufficientFundsException("Not Sufficient Funds");
        } else {
            balance -= amount;
            System.out.println("Withdrawn: Rs " + df.format(amount));
            System.out.println("Current Balance: Rs " + df.format(balance));
        }
    }

    public double getBalance() {
        return balance;
    }
}

public class BankingApplication {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Initial deposit
        System.out.print("Enter initial deposit amount: Rs ");
        double initialDeposit = scanner.nextDouble();

        if (initialDeposit < 0) {
            System.out.println("Initial deposit cannot be negative. Exiting application.");
            return;
        }

        BankAccount account = new BankAccount(initialDeposit);

        // Withdrawals
        while (true) {
            System.out.print("Enter amount to withdraw (or enter 0 to exit): Rs ");
            double withdrawalAmount = scanner.nextDouble();

            if (withdrawalAmount == 0) {
                System.out.println("Exiting the application.");
                break;
            }

            try {
                account.withdraw(withdrawalAmount);
            } catch (InsufficientFundsException e) {
                System.out.println(e.getMessage());
            }
        }

        scanner.close();
    }
}

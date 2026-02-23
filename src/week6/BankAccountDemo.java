package week6;
/*
 * Student ID: 22068093
 * Name: Quoc Vinh Pham
 * Campus: Parra south
 * Tutor Name: Your Tutor
 * Class Day: Thursday 
 * Class Time: 12pm-2pm
 */
import java.util.Scanner;

public class BankAccountDemo {
    public static void main(String[] args) {
        Scanner kb = new Scanner(System.in);

        System.out.print("Enter account number: ");
        String accNum = kb.nextLine();

        System.out.print("Enter account holder name: ");
        String holder = kb.nextLine();

        double balance;
        do {
            System.out.print("Enter starting balance: ");
            balance = kb.nextDouble();
            if (balance < 0) System.out.println("Balance must be non-negative.");
        } while (balance < 0);

        BankAccount account = new BankAccount(accNum, holder, balance);

        for (int month = 1; month <= 3; month++) {
            System.out.println("\n=== Month " + month + " ===");

            // Deposits
            System.out.print("How many deposits this month? ");
            int depCount = kb.nextInt();
            for (int i = 1; i <= depCount; i++) {
                double amount;
                do {
                    System.out.print("Deposit " + i + " amount: ");
                    amount = kb.nextDouble();
                    if (amount <= 0) System.out.println("Deposit must be positive.");
                } while (amount <= 0);
                account.deposit(amount);
            }

            // Withdrawals
            System.out.print("How many withdrawals this month? ");
            int wdCount = kb.nextInt();
            for (int i = 1; i <= wdCount; i++) {
                double amount;
                do {
                    System.out.print("Withdrawal " + i + " amount: ");
                    amount = kb.nextDouble();
                    if (amount <= 0 || amount > account.getBalance()) {
                        System.out.println("Invalid withdrawal (must be > 0 and ≤ balance).");
                    }
                } while (amount <= 0 || amount > account.getBalance());
                account.withdraw(amount);
            }

            System.out.println("\nAccount summary for month " + month + ":");
            System.out.println(account);

            account.resetMonth(); // reset for next month
        }

        kb.close();
    }
}

package week6;
/*
 * Student ID: 22068093
 * Name: Quoc Vinh Pham
 * Campus: Parra south
 * Tutor Name: Your Tutor
 * Class Day: Thursday 
 * Class Time: 12pm-2pm
 */
public class BankAccount {
    private double balance;
    private String accountNumber;
    private String accountHolder;

    // New fields
    private double monthDeposits;
    private double monthWithdrawals;

    // Constructor
    public BankAccount(String accountNumber, String accountHolder, double initialBalance) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = initialBalance;
        this.monthDeposits = 0;
        this.monthWithdrawals = 0;
    }

    // Deposit
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            monthDeposits += amount;
        } else {
            System.out.println("Deposit must be positive.");
        }
    }

    // Withdraw
    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            monthWithdrawals += amount;
        } else {
            System.out.println("Invalid withdrawal amount or insufficient funds.");
        }
    }

    // Getters
    public double getBalance() { return balance; }
    public double getMonthDeposits() { return monthDeposits; }
    public double getMonthWithdrawals() { return monthWithdrawals; }

    // Bonus eligibility
    public boolean eligibleForBonus() {
        return balance > 1000 && monthDeposits >= 200 && monthWithdrawals == 0;
    }

    // Reset month totals
    public void resetMonth() {
        monthDeposits = 0;
        monthWithdrawals = 0;
    }

    @Override
    public String toString() {
        return "Account Number: " + accountNumber +
               "\nAccount Holder: " + accountHolder +
               "\nBalance: $" + String.format("%.2f", balance) +
               "\nMonth Deposits: $" + String.format("%.2f", monthDeposits) +
               "\nMonth Withdrawals: $" + String.format("%.2f", monthWithdrawals) +
               "\nEligible for bonus: " + (eligibleForBonus() ? "Yes" : "No");
    }
}

package week5;
 	
public class BankAccount {
  private double balance;
  private String accountNumber;
  private String accountHolder;

  // Constructor
  public BankAccount(String accountNumber, String accountHolder, double initialBalance) {
      this.accountNumber = accountNumber;
      this.accountHolder = accountHolder;
      this.balance = initialBalance;
  }

  // Deposit
  public void deposit(double amount) {
      if (amount > 0) balance += amount;
  }

  // Withdraw
  public void withdraw(double amount) { 
      if (amount > 0 && amount <= balance) balance -= amount;
      else System.out.println("Insufficient funds."); // show if the withdraw money if more than a balance 	
  }

  // Get balance
  public double getBalance() {
      return balance;
  }

  public String toString() {
      return "Account Number: " + accountNumber +
             "\nAccount Holder: " + accountHolder +
             "\nBalance: $" + String.format("%.2f", balance);
  }
}

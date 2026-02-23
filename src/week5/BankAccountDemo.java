package week5;
/*
 * Student ID: 22068093
 * Name: Quoc Vinh Pham
 * Campus: Parra south
 * Tutor Name: Your Tutor
 * Class Day: Thursday 
 * Class Time: 12pm-2pm
 */
public class BankAccountDemo {
  public static void main(String[] args) {
      BankAccount acc = new BankAccount("363636", "ThanhHoa", 500.0);

      System.out.println("Initial account details:");
      System.out.println(acc);

      acc.deposit(200.0); // deposit 200
      System.out.println("\nAfter deposit:");
      System.out.println(acc);

      acc.withdraw(100.0); //deposit 100
      System.out.println("\nAfter withdrawal:");
      System.out.println(acc);

      acc.withdraw(1000.0);  // try withdraw 1000
  }
}
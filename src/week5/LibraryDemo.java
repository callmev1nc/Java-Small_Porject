package week5;
/*
 * Student ID: 22068093
 * Name: Quoc Vinh Pham
 * Campus: Parra south
 * Tutor Name: Your Tutor
 * Class Day: Thursday 
 * Class Time: 12pm-2pm
 */
public class LibraryDemo {
  public static void main(String[] args) {
      Book b1 = new Book("The Hobbit", "J.R.R. Tolkien", "123456");
      // Can make more bunch of book add later
      Patron p1 = new Patron("Bob", "P001");

      System.out.println("Initial state:");
      System.out.println(b1);
      System.out.println(p1);

      // Bob borrows the book
      b1.checkOut();
      p1.borrowBook();

      System.out.println("\nAfter borrowing:");
      System.out.println(b1);
      System.out.println(p1);

      // Bob returns the book
      b1.returnBook();
      p1.returnBook();

      System.out.println("\nAfter returning:");
      System.out.println(b1);
      System.out.println(p1);
  }
}

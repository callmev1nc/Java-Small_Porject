package week5;
/*
 * Student ID: 22068093
 * Name: Quoc Vinh Pham
 * Campus: Parra south
 * Tutor Name: Your Tutor
 * Class Day: Thursday 
 * Class Time: 12pm-2pm
 */
public class Patron {
  private String name;
  private String patronID;
  private int booksBorrowed;

  // Constructor
  public Patron(String name, String patronID) {
      this.name = name;
      this.patronID = patronID;
      this.booksBorrowed = 0;
  }

  // Getters
  public String getName() { return name; }
  public String getPatronID() { return patronID; }
  public int getBooksBorrowed() { return booksBorrowed; }

  // Setters
  public void setName(String name) { this.name = name; }
  public void setPatronID(String patronID) { this.patronID = patronID; }

  // Borrow and return
  public void borrowBook() { booksBorrowed++; }
  public void returnBook() { if (booksBorrowed > 0) booksBorrowed--; }

  public String toString() {
      return "Patron: " + name + " (ID: " + patronID + "), Books Borrowed: " + booksBorrowed;
  }
}
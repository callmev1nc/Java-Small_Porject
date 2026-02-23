package week5;
/*
 * Student ID: 22068093
 * Name: Quoc Vinh Pham
 * Campus: Parra south
 * Tutor Name: Your Tutor
 * Class Day: Thursday 
 * Class Time: 12pm-2pm
 */
public class Book {
  private String title;
  private String author;
  private String isbn;
  private boolean available;

  // Constructor
  public Book(String title, String author, String isbn) {
      this.title = title;
      this.author = author;
      this.isbn = isbn;
      this.available = true;
  }

  // Getters
  public String getTitle() { return title; }
  public String getAuthor() { return author; }
  public String getIsbn() { return isbn; }
  public boolean isAvailable() { return available; }

  // Setters
  public void setTitle(String title) { this.title = title; }
  public void setAuthor(String author) { this.author = author; }
  public void setIsbn(String isbn) { this.isbn = isbn; }

  // Borrow and return
  public void checkOut() { available = false; }
  public void returnBook() { available = true; }

  public String toString() {
      return "Book: " + title + " by " + author +
             " (ISBN: " + isbn + "), Available: " + available;
  }
}

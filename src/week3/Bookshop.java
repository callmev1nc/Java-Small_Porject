package week3;
/*
 * Student ID: 22068093
 * Name: Quoc Vinh Pham
 * Campus: Parra south
 * Tutor Name: Your Tutor
 * Class Day: Thursday 
 * Class Time: 12pm-2pm
 */
import java.util.Scanner;

public class Bookshop {
    public static void main(String[] args) {
        Scanner kb = new Scanner(System.in);
        boolean moreCustomers = true;

        while (moreCustomers) {
            System.out.println("Welcome to the Bookshop!");

            // Input price per book with do-while validation
            float pricePerBook;
            do {
                System.out.print("Enter price per book: $");
                pricePerBook = kb.nextFloat();
                if (pricePerBook <= 0) {
                    System.out.println("Invalid price. Please enter a value greater than 0.");
                }
            } while (pricePerBook <= 0);

            // Input quantity with do-while validation
            int quantity;
            do {
                System.out.print("Enter quantity: ");
                quantity = kb.nextInt();
                if (quantity <= 0) {
                    System.out.println("Invalid quantity. Please enter a value greater than 0.");
                }
            } while (quantity <= 0);

            // Calculate total cost
            float totalCost = pricePerBook * quantity;
            float cashPayment = 0;
            float creditPayment = 0;
            float change = 0;
            float owing = totalCost;

            // Payment type
            System.out.print("Enter payment type (cash/credit): ");
            String paymentType = kb.next();

            if (paymentType.equalsIgnoreCase("credit")) {
                creditPayment = totalCost;
                owing = 0;
            } else if (paymentType.equalsIgnoreCase("cash")) {
                System.out.print("Enter cash tendered: $");
                float tendered = kb.nextFloat();

                if (tendered >= totalCost) { // full cash payment
                    cashPayment = totalCost;
                    change = tendered - totalCost;
                    owing = 0;
                } else { // partial cash payment
                    cashPayment = tendered;
                    float remaining = totalCost - tendered;

                    System.out.print("Insufficient cash. Pay the remainder ($" 
                                      + String.format("%.2f", remaining) 
                                      + ") by credit? (yes/no): ");
                    String choice = kb.next();

                    if (choice.equalsIgnoreCase("yes")) {
                        creditPayment = remaining;
                        owing = 0;
                    } else {
                        System.out.println("Transaction cancelled.\n");
                        continue; // skip receipt, go to next customer
                    }
                }
            } else {
                System.out.println("Invalid payment type. Transaction cancelled.\n");
                continue;
            }

            // Print receipt
            System.out.println("\nPurchase Summary");
            System.out.println("=====================================");
            System.out.printf("Total Due: $ %.2f%n", totalCost);
            System.out.println("-------------------------------------");

            if (cashPayment > 0) {
                System.out.printf("Cash Payment: $ %.2f%n", cashPayment + change); // show tendered
                if (change > 0) {
                    System.out.printf("Change: $ %.2f%n", change);
                }
            }
            if (creditPayment > 0) {
                System.out.printf("Credit Card Payment: $ %.2f%n", creditPayment);
            }

            System.out.printf("Owing: $ %.2f%n", owing);
            System.out.println("=====================================");

            // Next customer?
            System.out.print("Next customer? (yes/no): ");
            String next = kb.next();
            if (next.equalsIgnoreCase("no")) {
                moreCustomers = false;
            }
        }

        System.out.println("All transactions done, Bookshop closed.");
        kb.close();
    }
}

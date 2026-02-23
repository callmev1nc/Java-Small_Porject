	package week2;
	/*
	 * Student ID: 22068093
	 * Name: Quoc Vinh Pham
	 * Campus: Parra south
	 * Tutor Name: Your Tutor
	 * Class Day: Thursday 
	 * Class Time: 12pm-2pm
	 */
import java.util.Scanner;

public class StockCommission {
    public static void main(String[] args) {
        Scanner kb = new Scanner(System.in);

        double sharePrice;
        int numberOfShares;

        // Get valid share price
        do {
            System.out.print("Enter the share price (greater than 0 and ≤ 500): ");
            sharePrice = kb.nextDouble();
            if (sharePrice <= 0 || sharePrice > 500) {
                System.out.println("Invalid share price. Please try again.");
            }
        } while (sharePrice <= 0 || sharePrice > 500);

        // Get valid number of shares
        do {
            System.out.print("Enter number of shares (between 100 and 100,000): ");
            numberOfShares = kb.nextInt();
            if (numberOfShares < 100 || numberOfShares > 100000) {
                System.out.println("Invalid number of shares. Please try again.");
            }
        } while (numberOfShares < 100 || numberOfShares > 100000);

        // Calculate amounts
        double stockCost = sharePrice * numberOfShares;
        double commission = stockCost * 0.0425;
        double total = stockCost + commission;

        // Display results
        System.out.printf("Amount paid for the stock alone: $%.2f%n", stockCost);
        System.out.printf("Commission: $%.2f%n", commission);
        System.out.printf("Total amount paid: $%.2f%n", total);

        kb.close();
    }
}

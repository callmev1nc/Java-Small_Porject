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

public class RodentsPopulation {
  public static void main(String[] args) {
    Scanner kb = new Scanner(System.in);

    int initialPopulation;
    double annualIncrease;
    int years;

    // Get initial population with validation
    do {
      System.out.print("Enter initial population of Rodents of Unusual Size (minimum 300): ");
      initialPopulation = kb.nextInt();
      if (initialPopulation < 300) {
        System.out.println("Error: Initial population must be at least 300.");
      }
    } while (initialPopulation < 300);

    // Get annual increase with validation
    do {
      System.out.print("Enter annual population increase percentage (non-negative): ");
      annualIncrease = kb.nextDouble();
      if (annualIncrease < 0) {
        System.out.println("Error: Annual increase cannot be negative.");
      }
    } while (annualIncrease < 0);

    // Get number of years with validation
    do {
      System.out.print("Enter number of years to estimate population (minimum 10): ");
      years = kb.nextInt();
      if (years < 10) {
        System.out.println("Error: Number of years must be at least 10.");
      }
    } while (years < 10);

    // Calculate and display yearly population
    double population = initialPopulation;
    System.out.println("Predicted Rodents of Unusual Size Population:");
    for (int year = 1; year <= years; year++) {
      System.out.printf("Year %d: %.0f%n", year, population);
      population = population + (population * annualIncrease / 100);
    }

    kb.close();
  }
}

package week4;
/*
 * Student ID: 22068093
 * Name: Quoc Vinh Pham
 * Campus: Parra south
 * Tutor Name: Your Tutor
 * Class Day: Thursday 
 * Class Time: 12pm-2pm
 */
import java.util.Scanner;

public class Rodents {
    public static void main(String[] args) {
        Scanner kb = new Scanner(System.in);

        float population;
        do { // do check the correct input 
            System.out.print("Enter initial population (minimum 1): ");
            population = kb.nextFloat();
            if (population < 1) {
                System.out.println("Invalid input. Please enter a value > = 1.");
            }
        } while (population < 1);

        float growthRate;
        do { // check the correct input 
            System.out.print("Enter growth rate (e.g. 0.2 for 20%, minimum 0): ");
            growthRate = kb.nextFloat();
            if (growthRate < 0) {
                System.out.println("Invalid input. Please enter a value > = 0.");
            }
        } while (growthRate < 0);

        int years;
        do { // check the correct input 
            System.out.print("Enter number of years (minimum 1): ");
            years = kb.nextInt();
            if (years < 1) {
                System.out.println("Invalid input. Please enter a value >= 1.");
            }
        } while (years < 1);

        // Calculation loop of the population 
        for (int year = 1; year <= years; year++) {
            population *= (1 + growthRate);
            System.out.printf("Year %d: %.0f%n", year, population); // %d replace interget and %.0f%n replace float or double 
        }

        kb.close();
    }
}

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

public class PowerTest {
    public static void main(String[] args) {
        Scanner kb = new Scanner(System.in);

        // Input
        System.out.print("Enter base: ");
        int base = validateInt(kb.nextInt());

        System.out.print("Enter exponent: ");
        int exponent = validateInt(kb.nextInt());

        // My method
        int myResult = power(base, exponent);

        // Math.pow
        double mathResult = Math.pow(base, exponent);

        System.out.println("My power result: " + myResult);
        System.out.println("Math.pow result: " + (int) mathResult);

        if (myResult == (int) mathResult) { // check if same or different result 
            System.out.println("SUCCESS");
        } else {
            System.out.println("FAILURE");
        }
        kb.close();
    }

    // Custom power method like math power
    public static int power(int base, int exponent) {
        int result = 1;
        for (int i = 1; i <= exponent; i++) { 
            result *= base; // it base times the exponent to get the result 
        }
        return result;
    }

    // Validation method (non-negative only)
    public static int validateInt(int num) {
        if (num < 0) {
            System.out.println("Negative number entered. Resetting to 0.");
            return 0;
        }
        return num;
    }
}
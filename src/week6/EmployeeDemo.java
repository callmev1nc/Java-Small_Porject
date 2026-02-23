package week6;
/*
 * Student ID: 22068093
 * Name: Quoc Vinh Pham
 * Campus: Parra south
 * Tutor Name: Your Tutor
 * Class Day: Thursday 
 * Class Time: 12pm-2pm
 */
import java.util.Scanner;

public class EmployeeDemo {
    public static void main(String[] args) {
        Scanner kb = new Scanner(System.in);

        // Cleaner object (hardcoded using setters)
        Employee cleaner = new Employee("John Doe", "Cleaner", 20, 25);

        // Technician object (input from keyboard)
        System.out.println("=== Enter Technician Details ===");
        System.out.print("Name: ");
        String name = kb.nextLine();

        System.out.print("Position: ");
        String position = kb.nextLine();

        double hours;
        do {
            System.out.print("Hours worked: ");
            hours = kb.nextDouble();
            if (hours < 0) System.out.println("Hours must be non-negative.");
        } while (hours < 0);

        double rate;
        do {
            System.out.print("Pay rate: ");
            rate = kb.nextDouble();
            if (rate < 0) System.out.println("Pay rate must be non-negative.");
        } while (rate < 0);

        Employee technician = new Employee(name, position, hours, rate);

        // Display both employees
        System.out.println("\n=== Employee Summary ===");
        System.out.println(cleaner);
        System.out.println();
        System.out.println(technician);

        kb.close();
    }
}

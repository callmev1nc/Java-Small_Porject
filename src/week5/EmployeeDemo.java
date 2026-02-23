package week5;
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

     
        Employee accountant = new Employee();
        System.out.println("\nAccountant details:");
        System.out.println(accountant);
        
        System.out.print("\nEnter staff ID: ");
        int id = kb.nextInt();
        kb.nextLine(); // consume newline

        System.out.print("Enter first name: ");
        String fname = kb.nextLine();

        System.out.print("Enter surname: ");
        String sname = kb.nextLine();

        System.out.print("Enter address: ");
        String addr = kb.nextLine();

        Employee geek = new Employee(id, fname, sname, addr);
        System.out.println("\nGeek details after creation:");
        System.out.println(geek);

        geek.setAnnualLeave(40);  // Set annual leave in days
        System.out.println("\nGeek details after leave set:");
        System.out.println(geek);

        
        System.out.print("\nEnter number of days to take leave: "); //Ask user how many days leave they want to
        int days = kb.nextInt();
        kb.nextLine(); 
        
        if (geek.requestLeave(days)) {
            System.out.println("Leave approved.");
        } else {
            System.out.println("Not enough leave available.");
        }

        System.out.println("\nGeek details after leave request:");
        System.out.println(geek);

        kb.close();
    }
}

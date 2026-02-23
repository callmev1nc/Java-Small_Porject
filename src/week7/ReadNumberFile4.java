package week7;
/*
 * Student ID: 22068093
 * Name: Quoc Vinh Pham
 * Campus: Parra south
 * Tutor Name: Your Tutor
 * Class Day: Thursday 
 * Class Time: 12pm-2pm
 */
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.util.InputMismatchException;

public class ReadNumberFile4 {
    public static void main(String[] args) {
        String[] files = {"numbers6.txt", "numbers99.txt"};

        for (String filename : files) {
            System.out.println("\nProcessing file: " + filename);
            File file = new File(filename);

            try (Scanner sc = new Scanner(file)) {

                // Check if file is empty
                if (!sc.hasNextLine()) {
                    System.out.println("The file " + filename + " is empty.");
                    continue;
                }

                while (sc.hasNextLine()) {
                    String line = sc.nextLine().trim();
                    if (line.isEmpty()) continue;

                    try (Scanner lineScanner = new Scanner(line)) {
                        int num1 = lineScanner.nextInt();
                        String str = lineScanner.next();
                        int num2 = lineScanner.nextInt();
                        System.out.println(num1 + " " + str + " " + num2);
                    } catch (InputMismatchException e) {
                        System.out.println("Error: Line does not match expected format -> " + line);
                    }
                }
            } catch (FileNotFoundException e) {
                System.out.println("Error: File not found - " + filename);
            }
        }
    }
}

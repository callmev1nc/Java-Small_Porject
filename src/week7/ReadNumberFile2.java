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

public class ReadNumberFile2 {
    public static void main(String[] args) {
        String[] files = {"numbers3.txt", "numbers4.txt", "numbers99.txt"};

        for (String filename : files) {
            System.out.println("\nProcessing file: " + filename);
            File file = new File(filename);
            try (Scanner sc = new Scanner(file)) {
                while (sc.hasNextLine()) {
                    String line = sc.nextLine().trim();
                    if (line.isEmpty()) continue;

                    try (Scanner lineScanner = new Scanner(line)) {
                        int num1 = lineScanner.nextInt();
                        int num2 = lineScanner.nextInt();
                        System.out.println(num1 + " " + num2);
                    } catch (InputMismatchException e) {
                        System.out.println("Bad data in file. Please inspect file.");
                    }
                }
            } catch (FileNotFoundException e) {
                System.out.println("File not found.");
            }
        }
    }
}

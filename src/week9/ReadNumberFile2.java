package week9;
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

public class ReadNumberFile2 {
    public static void main(String[] args) {
        // Keep your string array of filenames
        String[] files = {"numbers3.txt", "numbers4.txt", "numbers99.txt"};

        for (String filename : files) {
            System.out.println("\nProcessing file: " + filename);
            File file = new File(filename);

            try (Scanner fileScanner = new Scanner(file)) {

                // Check if file is empty
                if (!fileScanner.hasNextLine()) {
                    System.out.println("The file " + filename + " is empty.");
                    continue;
                }

                int lineNumber = 0;
                while (fileScanner.hasNextLine()) {
                    String line = fileScanner.nextLine().trim();
                    lineNumber++;

                    if (!line.isEmpty()) {
                        String[] numbers = line.split("\\s+");
                        try {
                            if (numbers.length == 2) {
                                int num1 = Integer.parseInt(numbers[0]);
                                int num2 = Integer.parseInt(numbers[1]);
                                System.out.println(num1 + " " + num2);
                            } else if (numbers.length == 1) {
                                System.out.println("Warning: Line " + lineNumber +
                                        " has only one number: " + numbers[0]);
                            } else {
                                System.out.println("Warning: Line " + lineNumber +
                                        " has " + numbers.length + " numbers (expected 2): " + line);
                            }
                        } catch (NumberFormatException e) {
                            System.out.println("Warning: Line " + lineNumber +
                                    " contains invalid number format: " + line);
                        }
                    }
                }

                System.out.println("Finished reading file: " + filename);

            } catch (FileNotFoundException e) {
                System.out.println("Error: File not found - " + filename);
            }
        }
    }
}

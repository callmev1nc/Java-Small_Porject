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

public class ReadNumberFile1 {
    public static void main(String[] args) {
        String[] files = {"numbers.txt", "numbers1.txt", "numbers2.txt", "numbers99.txt"};

        for (String filename : files) {
            System.out.println("\nProcessing file: " + filename);
            File file = new File(filename);

            try (Scanner sc = new Scanner(file)) {
                if (!sc.hasNextLine()) {
                    System.out.println("File is empty.");
                    continue; // go to the next file
                }

                while (sc.hasNextLine()) {
                    String line = sc.nextLine().trim();

                    if (line.isEmpty()) {
                        // skip blank lines
                        continue;
                    }

                    try {
                        int num = Integer.parseInt(line);
                        System.out.println(num);
                    } catch (NumberFormatException e) {
                        System.out.println("Bad data in file: " + line);
                    }
                }

            } catch (FileNotFoundException e) {
                System.out.println("File not found.");
            }
        }
    }
}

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

public class ClimateAnalysisB {
    public static void main(String[] args) {
        String filename = "TempChange_1961-2022.txt";
        File file = new File(filename);

        try (Scanner input = new Scanner(file)) {
            System.out.println("File Processed: " + filename);
            System.out.printf("%-15s %-5s %6s%n", "Country", "Code", "Avg");
            System.out.println("--------------------------------");

            while (input.hasNextLine()) {
                try {
                    String country = input.next();
                    String code = input.next();
                    double sum = 0.0;
                    int count = 0;

                    while (input.hasNextDouble()) {
                        sum += input.nextDouble();
                        count++;
                    }

                    double avg = count > 0 ? sum / count : 0.0;
                    System.out.printf("%-15s %-5s %6.3f%n", country, code, avg);

                    if (input.hasNextLine()) {
                        input.nextLine();
                    }

                } catch (InputMismatchException e) {
                    System.out.println("Bad data in file. Please inspect file.");
                    if (input.hasNextLine()) {
                        input.nextLine();
                    }
                }
            }

        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + filename);
        }
    }
}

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

public class ClimateAnalysis {
    public static void main(String[] args) {
        String[] files = {
            "TempChange_1970-1979.txt",
            "TempChange_1980-1989.txt",
            "TempChange_1990-1999.txt",
            "TempChange_2000-2009.txt",
            "TempChange_2010-2019.txt"
        };

        for (String filename : files) {
            processFile(filename);
            System.out.println();
        }
    }

    private static void processFile(String filename) {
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

                    for (int i = 0; i < 10; i++) { // 10 years
                        if (input.hasNextDouble()) {
                            sum += input.nextDouble();
                            count++;
                        } else {
                            throw new InputMismatchException();
                        }
                    }

                    double avg = sum / count;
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

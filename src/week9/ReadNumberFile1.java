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
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ReadNumberFile1 {

    public static void main(String[] args) {
        String[] files = {"numbers.txt", "numbers1.txt", "numbers2.txt", "numbers99.txt"};

        for (String filename : files) {
            System.out.println("\nProcessing file: " + filename);

            List<Integer> numbers = readNumbersFromFile(filename);

            if (numbers == null) {
                System.out.println("File not found.");
                continue;
            }

            if (numbers.isEmpty()) {
                System.out.println("No valid numbers in file.");
                continue;
            }

            // Print numbers
            System.out.println("Numbers read:");
            for (int num : numbers) {
                System.out.println(num);
            }

            // Extra: statistics
            System.out.println("Sum = " + calculateSum(numbers));
            System.out.println("Average = " + calculateAverage(numbers));
            System.out.println("Largest = " + findLargest(numbers));
        }
    }

    // Reads numbers safely from file
    public static List<Integer> readNumbersFromFile(String filename) {
        File file = new File(filename);
        List<Integer> numbers = new ArrayList<>();

        try (Scanner sc = new Scanner(file)) {
            while (sc.hasNextLine()) {
                String line = sc.nextLine().trim();
                if (line.isEmpty()) continue; // skip blanks

                try {
                    numbers.add(Integer.parseInt(line));
                } catch (NumberFormatException e) {
                    System.out.println("Bad data in file: " + line);
                }
            }
        } catch (FileNotFoundException e) {
            return null; 
        }

        return numbers;
    }

    // Utility methods
    public static int calculateSum(List<Integer> numbers) {
        int sum = 0;
        for (int n : numbers) sum += n;
        return sum;
    }

    public static double calculateAverage(List<Integer> numbers) {
        if (numbers.isEmpty()) return 0;
        return (double) calculateSum(numbers) / numbers.size();
    }

    public static int findLargest(List<Integer> numbers) {
        int max = numbers.get(0);
        for (int n : numbers) {
            if (n > max) max = n;
        }
        return max;
    }
}

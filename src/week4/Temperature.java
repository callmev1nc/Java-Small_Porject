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

public class Temperature {
    public static void main(String[] args) {
        Scanner kb = new Scanner(System.in);

        int freezingCount = 0, coldCount = 0, mildCount = 0, warmCount = 0, hotCount = 0, extremeCount = 0;
        double freezingTotal = 0, coldTotal = 0, mildTotal = 0, warmTotal = 0, hotTotal = 0, extremeTotal = 0;

        System.out.println("Welcome to the Sydney Daily Maximum Temperature Analyser!");
        System.out.println("Enter the daily maximum temperatures for Sydney. Enter -999 to finish.");

        int day = 0; // start at 0

        while (true) {
            System.out.print("Enter temperature for day " + (day + 1) + "( minimum 1 , maximum 50 ) :");
            double temp = kb.nextDouble();

            if (temp == -999) break;  //when press -999 it stop and show the result 
            if (temp < -10 || temp > 50) continue; //valid range to coutinue the loop 
            // temperature check 
            if (temp < 0) { 
                freezingCount++; 
                freezingTotal += temp; 
                
            }
            else if (temp < 10) { 
                coldCount++; 
                coldTotal += temp; 
            }
            else if (temp < 20) { 
                mildCount++; 
                mildTotal += temp; 
            }
            else if (temp < 30) { 
                warmCount++; 
                warmTotal += temp; 
            }
            else if (temp < 40) { 
                hotCount++; 
                hotTotal += temp; 
            }
            else { 
                extremeCount++; 
                extremeTotal += temp; 
            }

            day++; // increment after valid entry until type -999
        }

        // Print the result 
        System.out.println("===== Temperature Analysis =====");
        printCategory("Freezing", freezingCount, freezingTotal);
        printCategory("Cold", coldCount, coldTotal);
        printCategory("Mild", mildCount, mildTotal);
        printCategory("Warm", warmCount, warmTotal);
        printCategory("Hot", hotCount, hotTotal);
        printCategory("Extreme", extremeCount, extremeTotal);
        
        kb.close();
    }
    
    public static void printCategory(String name, int count, double total) {
        if (count == 0) {
            System.out.printf("%s: %d day(s), average temperature: N/A%n", name, count);
        } else {
            System.out.printf("%s: %d day(s), average temperature: %.1f°C%n",  name, count, total / count);
        }
    }
}
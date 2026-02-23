	package week2;
	/*
	 * Student ID: 22068093
	 * Name: Quoc Vinh Pham
	 * Campus: Parra south
	 * Tutor Name: Your Tutor
	 * Class Day: Thursday 
	 * Class Time: 12pm-2pm
	 */
	import java.util.Scanner;
	
	public class CalorieWatcher {
	    public static void main(String[] args) {
	        Scanner kb = new Scanner(System.in);
	
	        float totalCookies = 40;
	        double servings = 10;
	        double caloriesPerServe = 300;
	       
	        System.out.print("Enter the number of cookies eaten from 1 to 40 : ");
	        int cookiesEaten = kb.nextInt();
	        
	        // make valid input 
	        if (cookiesEaten < 1 || cookiesEaten > 40) { // max cookies is 40 and minimum 40 for estimate 
	            System.out.println("Error: Number of cookies must be between 1 and 40.");
	        } else {
	         double caloriesPerCookie = (servings * caloriesPerServe) / totalCookies;
	         double totalCalories = cookiesEaten * caloriesPerCookie;
	            System.out.println("You consumed " + totalCalories + " calories when you ate " + cookiesEaten + " cookies.");
	        }
	
	        kb.close();
	    }
	}
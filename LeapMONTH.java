/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package exam.vup;


        
import java.util.Scanner;

public class LeapMONTH {

    int year;               // The year to check
    boolean isLeapYear;     // True if the year is a leap year

    // Method to determine if a year is a leap year
    public boolean checkLeapYear(int year) {
        boolean isLeap = (year % 4 == 0);
        isLeap = isLeap && (year % 100 != 0);
        isLeap = isLeap || (year % 400 == 0);
        return isLeap;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        LeapMONTH leapChecker = new LeapMONTH();

        // Input year
        System.out.print("Enter the year: ");
        leapChecker.year = input.nextInt();

        // Determine if the year is a leap year
        leapChecker.isLeapYear = leapChecker.checkLeapYear(leapChecker.year);

        // Check if February is a leap month
        if (leapChecker.isLeapYear) {
            System.out.println("February " + leapChecker.year + " is a leap month.");
        } else {
            System.out.println("February " + leapChecker.year + " is not a leap month.");
        }

        input.close();
    }
}

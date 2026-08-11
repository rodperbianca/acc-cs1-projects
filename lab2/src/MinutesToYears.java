/* Bia Rodrigues Pereira 8/25/2025 lab 2
2.7 Write a program that prompts the user to enter the minutes (e.g., 1 billion),
and displays the maximum number of years and remaining days for the minutes.
For simplicity, assume that a year has 365 days. Here is a sample run: */

import java.util.Scanner;
public class MinutesToYears {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the number of minutes: ");
        int minutes = input.nextInt();
        int yearsInMinutes = minutes / 525600;
        // getting the remainder of minutes to turn into days in the next two lines.
        int remindYears = yearsInMinutes * 525600;
        int remindYears2 = minutes - remindYears;
        int minutesInDays = remindYears2 / 1440;
        System.out.println(minutes + " minutes is approximately " + yearsInMinutes + " years and " + minutesInDays + " days.");
    }
}

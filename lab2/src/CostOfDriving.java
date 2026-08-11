/* Bia Rodrigues Pereira 8/25/2025 lab 2
2.23 Write a program that prompts the user to enter the distance to drive,
the fuel efficiency of the car in miles per gallon,
and the price per gallon then displays the cost of the trip.*/

import java.util.Scanner;
public class CostOfDriving {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the driving distance: ");
        double drivingDistance = input.nextDouble();
        System.out.print("Enter miles per gallon: ");
        double milesGallon = input.nextDouble();
        System.out.print("Enter price per gallon: ");
        double priceGallon = input.nextDouble();
        // calculating the program
        double totalMiles = drivingDistance / milesGallon;
        double totalCost = totalMiles * priceGallon;
        // rounding for 2 decimals place; x and y because I got no creativity
        int x = (int) (totalCost * 100);
        double y = x / 100.0;
        System.out.println("The cost of driving is $" + y);
    }
}

/* Bia Rodrigues Pereira 8/25/2025 lab 2
2.9 Average acceleration is defined as the change of velocity divided by the time taken to make the change,
as given by the following formula: Write a program that prompts the user to enter the starting velocity
 in meters/second, the ending velocity  in meters/second, and the time span t in seconds,
 then displays the average acceleration. */

import java.util.Scanner;
public class AverageAcceleration {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter v0, v1, and t: ");
        double v0 = input.nextDouble();
        double v1 = input.nextDouble();
        double t = input.nextDouble();
        double averageAcceleration = (v1 - v0) / t;
        System.out.println("The average acceleration is " + averageAcceleration);
    }
}

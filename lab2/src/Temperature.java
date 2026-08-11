/* Bia Rodrigues Pereira aug 2025 lab 2
2.1 Write a program that reads a Celsius degree in a double value from the console,
then converts it to Fahrenheit, and displays the result.
The formula for the conversion is as follows: */

import java.util.Scanner;
public class Temperature {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a degree in Celsius: ");
        double celsius = input.nextDouble();
        double celsiusToFahrenheit = (9.0 / 5) * celsius + 32;
        System.out.println(celsius + " Celsius is " + celsiusToFahrenheit + " Fahrenheit");
    }
}
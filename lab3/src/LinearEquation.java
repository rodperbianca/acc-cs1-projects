/* Bianca Rodrigues Pereira
9/5/2025
Lab 3 exercise 3.3
A linear equation can be solved using Cramer’s rule. Write a program that prompts the user to enter
a, b, c, d, e, and f and displays the result. If  is , report that "The equation has no solution." */

import java.util.Scanner;
public class LinearEquation {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a, b, c, d, e, f: ");
        double a = input.nextDouble();
        double b = input.nextDouble();
        double c = input.nextDouble();
        double d = input.nextDouble();
        double e = input.nextDouble();
        double f = input.nextDouble();
        double denominator = a * d - b * c;
        double x = (e * d - b * f) / denominator;
        double y = (a * f - e * c) / denominator;
        if (denominator != 0) {
            System.out.println("x is " + x + " and y is " + y);}
        else {
            System.out.println("The equation has no solution");
        }
    }
}

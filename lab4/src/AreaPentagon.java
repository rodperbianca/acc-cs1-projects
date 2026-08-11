/* Bianca Rodrigues Pereira
9/15/2025
Lab4 exercise 4.1
Write a program that prompts the user to enter the length from the center of
a pentagon to a vertex and computes the area of the pentagon */

import java.util.Scanner;
public class AreaPentagon {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the length from the center to a vertex: ");
        double lengthCenterToVertex = input.nextDouble();
        double sideFormula = 2 * lengthCenterToVertex * Math.sin(Math.PI / 5);
        double area =(5 * Math.pow(sideFormula,2)) / ( 4 * Math.tan(Math.PI/5));
        System.out.printf("The area of the pentagon is %4.2f", area);
    }
}
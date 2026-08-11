/* Bianca Rodrigues Pereira
9/8/2025
Lab 3 exercise 3.19
Write a program that reads three edges for a triangle and computes the perimeter if the input is valid.
Otherwise, display that the input is invalid. The input is valid if the sum of every pair of two edges
is greater than the remaining edge. */

import java.util.Scanner;
public class PerimeterTriangle {
    public static void main(String[] args) {
     Scanner input = new Scanner(System.in);
        System.out.print("Enter three edges of a triangle: ");
      double a = input.nextDouble();
      double b = input.nextDouble();
      double c = input.nextDouble();
      double perimeter = a + b + c;
      if ((a + b) > c && (a + c) > b && (b + c) > a) {
          System.out.println("The perimeter of the triangle is " + perimeter);}
      else {
              System.out.println("Not a triangle");
          }
    }
}

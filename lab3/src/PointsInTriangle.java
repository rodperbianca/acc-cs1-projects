/* Bianca Rosdrigues Pereira
9/8/2025
Lab 3 exercise 3.27
Suppose a right triangle is placed in a plane as shown below. The right-angle point is placed at (0, 0),
and the other two points are placed at (200, 0) and (0, 100). Write a program that prompts the user to enter
a point with x- and y-coordinates and determines whether the point is inside the triangle */

import java.util.Scanner;
public class PointsInTriangle {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a point's x- and y- coordinates: ");
        double x = input.nextDouble();
        double y = input.nextDouble();
        // slope intercept form (hypotenuse) y = (-1/2) * x + 100
        double slopeForm = (- 1.0 / 2) * x + 100;
        double valueY = y - slopeForm;
        // not accept negative values
        if (x < 0 || y < 0) {
            System.out.println("The point is not in the triangle");
        }
        else if (valueY <= 0) {
            System.out.println("The point is in the triangle");
        }
        else {
            System.out.println("The point is not in the triangle");
        }
    }
}

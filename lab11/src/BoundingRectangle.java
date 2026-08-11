/* Bia Pereira
11/06/2025
lab11 exercise 10.15
Write a method that returns a bounding rectangle for a set of points in a two-dimensional plane
Write a test program that prompts the user to enter five points and displays the bounding rectangle’s center, width, and height*/

import java.util.Scanner;

public class BoundingRectangle {
    public static MyRectangle2D getRectangle(double[][] points) {
        double minX = points[0][0];
        double maxX = points[0][0];
        double minY = points[0][1];
        double maxY = points[0][1];

        for (int i = 1; i < points.length; i++) {
            double x  = points[i][0];
            double y  = points[i][1];

            if (x < minX) {
                minX = x;
            }
            if (x > maxX) {
                maxX = x;
            }
            if (y < minY) {
                minY = y;
            }
            if (y > maxY) {
                maxY = y;
            }
        }
        double centerX = (maxX + minX)/2;
        double centerY = (maxY + minY)/2;
        double width = maxX - minX;
        double height = maxY - minY;

        return new MyRectangle2D(centerX, centerY, width, height);
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter five points: ");

        double[][] points = {{input.nextDouble(), input.nextDouble()},
                {input.nextDouble(), input.nextDouble()},
                {input.nextDouble(), input.nextDouble()},
                {input.nextDouble(), input.nextDouble()},
                {input.nextDouble(), input.nextDouble()},};

        MyRectangle2D rectangle = getRectangle(points);
        System.out.printf("The bounding rectangle's center (%.2f,%.2f), width %.2f, height %.2f"
                , rectangle.getX(), rectangle.getY(), rectangle.getWidth(), rectangle.getHeight());
    }
}

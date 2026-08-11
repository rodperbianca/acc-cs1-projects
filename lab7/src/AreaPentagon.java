/* Bianca Rodrigues Pereira
10/08/2025
lab7 exercise 6.35
Write a method that returns the area of a pentagon.
Write a main method that prompts the user to enter the side of a pentagon and displays its area */
import java.util.Scanner;
public class AreaPentagon {
    public static double area(double side) {
        return (5 * Math.pow(side,2)) / (4 * Math.tan(Math.PI / 5));
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the side: ");
        double side = input.nextDouble();
        System.out.println("The area of the pentagon is " + area(side));
    }
}

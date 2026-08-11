/* Bianca Rodrigues Pereira
9/5/2025
Lab 3 exercise 3.1
Write a program that prompts the user to enter values for a, b, and c and displays the result
based on the discriminant. If the discriminant is positive, display two roots. If the discriminant is 0,
display one root. Otherwise, display "The equation has no real roots." */


import java.util.Scanner;
public class QuadraticFormula {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a, b and c: ");
        double a = input.nextDouble();
        double b = input.nextDouble();
        double c = input.nextDouble();
        double discriminant = Math.pow(b,2) - 4 * a * c;
        double equation1 = (- b - Math.pow(discriminant, 0.5)) / (2 * a);
        double equation2 = (- b + Math.pow(discriminant, 0.5)) / (2 * a);
        if (discriminant > 0) {
            System.out.println("The equation has two roots " + equation1 + " and " + equation2);}
        else if (discriminant == 0) {
            System.out.println("The equation has one root " + equation1);}
        else {
            System.out.println("The equation has no real roots");
        }
    }
}

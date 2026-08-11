/* Bia Rodrigues Pereira aug 2025 lab 2
2.5 Write a program that reads the subtotal and the gratuity rate, then computes the gratuity and total.
For example, if the user enters 10 for subtotal and 15% for gratuity rate,
the program displays $1.5 as gratuity and $11.5 as total. */

import java.util.Scanner;
public class Gratuity {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a subtotal and a gratuity rate: ");
        double subtotal = input.nextDouble();
        double gratuity = input.nextDouble();
        double gratuityAmount = gratuity / 100 * subtotal;
        double totalAmount = subtotal + gratuityAmount;
        System.out.println("The gratuity is $" + gratuityAmount + " and total is $" + totalAmount);
    }
}

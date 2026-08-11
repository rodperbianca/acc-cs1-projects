/* Bianca Rodrigues Pereira
29/9/2025
lab6 exercise 5.31
Financial application: compute CD value. Suppose you put $10,000 into a CD with an annual
percentage yield of 5.75%. Write a program that prompts the user to enter an amount (e.g., ),
the annual percentage yield (e.g., ), and the
number of months (e.g., ) and displays a table*/

import java.util.Scanner;
public class FinancialApplication {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the initial deposit amount: ");
        double initialDeposit = input.nextDouble();
        System.out.print("Enter annual percentage yield: ");
        double annualPercentage = input.nextDouble();
        System.out.print("Enter maturity period (number of months): ");
        int numMonths = input.nextInt();
        int i = 1;
        System.out.println("Month    CD Value");
        double j = initialDeposit;

        while (i <= numMonths) {
            double calculation = (j + j * annualPercentage / 1200);
            System.out.printf("%2d       %.2f\n", i , calculation);
            j = calculation;
            i++;

        }
    }
}
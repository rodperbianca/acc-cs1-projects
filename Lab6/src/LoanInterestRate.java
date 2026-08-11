/* Bianca Rodrigues Pereira
9/29/2025
lab6 exercise 5.21
Write a program that lets the user enter the loan amount and loan period in years, and displays
the monthly and total payments for each interest rate starting from 5% to 8%, with an increment of 1/8. */

import java.util.Scanner;
public class LoanInterestRate {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Loan Amount: ");
        double loanAmount = input.nextDouble();
        System.out.print("Number of Years: ");
        double numYears = input.nextDouble();
        double i = 5;

        System.out.println("Interest Rate   Monthly Payment   Total Payment");
        while (i <= 8) {
            double monthlyRate = i / 1200;
            double monthlyPayment = loanAmount * monthlyRate / (1 - 1 / Math.pow(1 + monthlyRate, numYears * 12));
            double totalPayment = monthlyPayment * numYears * 12;
            System.out.printf("%.3f%%          %.2f            %.2f\n", i, monthlyPayment , totalPayment);
            i+= (1 / 8.0);

        }


    }
}


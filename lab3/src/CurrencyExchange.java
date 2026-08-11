/* Bianca Rodrigues Pereira
9/8/2025
Lab 3 exercise 3.31
Write a program that prompts the user to enter the exchange rate from currency in U.S. dollars to Chinese RMB*/

import java.util.Scanner;
public class CurrencyExchange {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the exchange rate from dollars to RBM: ");
        double exchangeRate = input.nextDouble();
        System.out.print("Enter 0 to convert dollars to RBM and 1 vice versa: ");
        int dollarsRBM = input.nextInt();
        if (dollarsRBM == 0) {
            System.out.print("Enter the dollar amount: ");
            double dollarAmount = input.nextDouble();
            double calculationDollarsToRBM = dollarAmount * exchangeRate;
            System.out.println("$" + dollarAmount + " is " + calculationDollarsToRBM + " yuan");
        }
        else if (dollarsRBM == 1) {
            System.out.print("Enter the RBM amount: ");
            double RBMAmount = input.nextDouble();
            double calculationRBMToDollars = RBMAmount / exchangeRate;
            // x and y just to turn into two decimals
            int x = (int) (calculationRBMToDollars * 100);
            double y = x / 100.0;
            System.out.println(RBMAmount + " yuan is $" + y);
        }
        else {
            System.out.println("Incorrect number choice");}
        }
    }

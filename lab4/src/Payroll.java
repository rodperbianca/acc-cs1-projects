/*Bianca Rodrigues Pereira
9/17/2025
lab4 exercise 4.23
Write a program that reads the following information and prints a payroll statement: */

import java.util.Scanner;
public class Payroll {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter employee's name: ");
        String employeeName = input.nextLine();
        System.out.print("Enter the number of hours worked in a week: ");
        double hoursWorded = input.nextDouble();
        System.out.print("Enter hourly pay rate: ");
        double hourlyPay = input.nextDouble();
        System.out.print("Enter federal tax withholding rate: ");
        double federalTax = input.nextDouble();
        System.out.print("Enter state tax withholding rate: ");
        double stateTax = input.nextDouble();
        // calculating taxes
        double weekPayment = (hoursWorded * hourlyPay);
        double federalTaxCalc = (int)((((weekPayment * federalTax) / 100) * 100) * 100) / 100.0;
        double stateTaxCalc = (int)((((weekPayment * stateTax) / 100) * 100) * 100) / 100.0;
        double totalDeduction = (federalTaxCalc + stateTaxCalc);
        double netPay = (int)((weekPayment - totalDeduction) * 100) / 100.0;


        System.out.println("Employee Name: " + employeeName);
        System.out.println("Hours Worked: " + hoursWorded);
        System.out.printf("Pay Rate: $%.2f" , hourlyPay);
        System.out.printf("\nGross Pay: $%.2f", weekPayment);
        System.out.println("\nDeductions:");
        System.out.printf("\t Federal Withholding (%4.1f%%): $%.2f\n", (federalTax * 100), federalTaxCalc);
        System.out.printf("\t State Withholding (%.1f%%): $%.2f\n", (stateTax * 100), stateTaxCalc);
        System.out.printf("\t Total Deduction: $%.2f\n", totalDeduction);
        System.out.println("Net Pay: $" + netPay);
        //the net pay is one cent more than the example but 97.50-28.27 is 69.23 and not 69.22, so I can't fix it
    }
}

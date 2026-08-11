/* Bianca Rodrigues Pereira
10/15/2025
lab8 exercise 7.11
Write a test program that prompts the user to enter 10 numbers and displays the mean and standard deviation */

import java.util.Scanner;
public class MeanDeviation {
    public static double deviation(double[] x){
        double result = 0;
        for (int i = 0; i < x.length; i++){
            result += Math.pow((x[i] - mean(x)),2);
        }
        return Math.sqrt(result / 9);
    }
    public static double mean(double[] x){
        double num = x[0];
        for (int i = 1; i < x.length; i++){
            num += x[i];
        }
        return num / 10;
    }
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.print("Enter 10 numbers: ");
        double[] x = {input.nextDouble(), input.nextDouble(),input.nextDouble(), input.nextDouble(),input.nextDouble(),
                input.nextDouble(),input.nextDouble(), input.nextDouble(),input.nextDouble(), input.nextDouble()};

        System.out.printf("The mean is %.2f\n" , mean(x));
        System.out.printf("The standard deviation is %.5f" , deviation(x));

    }
}

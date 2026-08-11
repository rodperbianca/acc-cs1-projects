/* Bianca Rodrigues Pereira
10/23/2025
lab9 exercise 8.1
Write a method that returns the sum of all the elements in a specified column in a matrix */

import java.util.Scanner;
public class SumColumn {
    public static double sumColumn(double[][] m, int columnIndex){
        double total = 0;
            for(int row = 0; row < m.length; row++){
                total += m[row][columnIndex];
        }
        return total;
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter a 3-by-4 matrix row by row:");

        double[][] m = {{input.nextDouble(), input.nextDouble(), input.nextDouble(), input.nextDouble()},
                {input.nextDouble(), input.nextDouble(), input.nextDouble(), input.nextDouble()},
                {input.nextDouble(), input.nextDouble(), input.nextDouble(), input.nextDouble()}};

        for (int i = 0; i < m[0].length; i++){
            System.out.println("Sum of elements at column " + i + " is " + sumColumn(m,i));
        }
    }
}
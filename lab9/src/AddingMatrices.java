/* Bianca Rodrigues Pereira
10/22/2025
lab9 exercise 8.5
Write a method to add two matrices */

import java.util.Scanner;
public class AddingMatrices {
    public static double[][] addMatrix(double[][] a, double [][] b){
        double[][] total = new double[3][3];
        for(int i = 0; i < a.length; i++) {
            for(int j = 0; j < a[i].length; j++) {
                total[i][j] = a[i][j] + b[i][j];
            }
        }
        return total;
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter matrix1: ");
        double[][] a = {{input.nextDouble(), input.nextDouble(), input.nextDouble()},
                {input.nextDouble(), input.nextDouble(), input.nextDouble()},
                {input.nextDouble(), input.nextDouble(), input.nextDouble()}};
        System.out.print("Enter matrix2: ");
        double[][] b = {{input.nextDouble(), input.nextDouble(), input.nextDouble()},
                {input.nextDouble(), input.nextDouble(), input.nextDouble()},
                {input.nextDouble(), input.nextDouble(), input.nextDouble()}};
        System.out.println("The matrices are added as follows");


        System.out.println(a[0][0] + " " + a[0][1] + " " + a[0][2] + "   " + b[0][0] + " " + b[0][1] + " " + b[0][2] + "   " + addMatrix(a,b)[0][0] + " " + addMatrix(a,b)[0][1] + " " + addMatrix(a,b)[0][2]);
        System.out.println(a[1][0] + " " + a[1][1] + " " + a[1][2] + " + " + b[1][0] + " " + b[1][1] + " " + b[1][2] + " = " + addMatrix(a,b)[1][0] + " " + addMatrix(a,b)[1][1] + " " + addMatrix(a,b)[1][2]);
        System.out.println(a[2][0] + " " + a[2][1] + " " + a[2][2] + "   " + b[2][0] + " " + b[2][1] + " " + b[2][2] + "   " + addMatrix(a,b)[2][0] + " " + addMatrix(a,b)[2][1] + " " + addMatrix(a,b)[2][2]);
    }
}

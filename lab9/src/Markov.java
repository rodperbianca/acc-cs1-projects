/* Bianca Rodrigues Pereira
10/24/2025
lab9 exercise 8.25
Write a method to check whether a matrix is a Markov matrix */

import java.util.Scanner;
public class Markov {
    public static boolean isMarkovMatrix(double[][] m) {
        for (int column = 0; column < m[0].length; column++) {
            double total = 0;
            for (int row = 0; row < m.length; row++) {
                if (m[row][column] < 0)
                    return false;
                 total += m[row][column]; }
            if (total > 1)
                return false;
            }
        return true;
        }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter a 3-by-3 matrix row by row:");
        double[][] m = {{input.nextDouble(), input.nextDouble(), input.nextDouble()} ,
                {input.nextDouble(), input.nextDouble(), input.nextDouble()} ,
                {input.nextDouble(), input.nextDouble(), input.nextDouble()}};

        if (isMarkovMatrix(m)) {
            System.out.println("It is a Markov matrix"); }
        else {
            System.out.println("It is not a Markov matrix");

        }

    }
}

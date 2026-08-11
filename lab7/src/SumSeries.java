/* Bianca Rodrigues Pereira
10/06/2025
lab7 exercise 6.13
This program sum the Sum method results */

public class SumSeries {
    public static double Sum(double number){
        return (number / (number + 1));
    }
    public static void main(String[] args) {
        double number = 1;
        double result = Sum(number);
        System.out.println("i\tm(i)");
        for (int i = 1; i <= 20; number++, result+=Sum(number), i++) {
            System.out.printf("%d\t%.4f\n" , i , result);
        }
    }
}

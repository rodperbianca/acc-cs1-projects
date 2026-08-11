/* Bianca Rodrigues Pereira
13/10/2025
lab8 exercise 7.25
Write a method for solving a quadratic equation*/
import java.util.Scanner;
public class QuadraticFormula {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a, b and c: ");
        double[] eqn = {input.nextDouble(), input.nextDouble(), input.nextDouble()};
        double[] roots = new double[2];
        System.out.println("Number of roots: " + solveQuadratic(eqn, roots));

        for (int i = 0; i < solveQuadratic(eqn, roots); i++){
            System.out.println("The roots are: " + roots[i]);
        }
    }
    public static int solveQuadratic(double[] eqn, double[] roots){
        double a = eqn[0];
        double b = eqn[1];
        double c = eqn[2];
        double discriminant = Math.pow(b,2) - 4 * a * c;
        if (discriminant > 0) {
            roots[0] = (- b - Math.sqrt(discriminant)) / (2 * a);
            roots[1] = (- b + Math.sqrt(discriminant)) / (2 * a);
            return 2;}
        else if (discriminant == 0){
            roots[0] = - b / (2 * a);
        return 1;}
        else
            return 0;
    }
}
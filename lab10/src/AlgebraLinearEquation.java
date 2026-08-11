/* Bianca Pereira
10/28/2025
lab10 exercise 9.11
This program creates a class that solves linear equation and outputs the results */

import java.util.Scanner;
public class AlgebraLinearEquation {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a: ");
        double a = input.nextDouble();
        System.out.print("Enter b: ");
        double b = input.nextDouble();
        System.out.print("Enter c: ");
        double c = input.nextDouble();
        System.out.print("Enter d: ");
        double d = input.nextDouble();
        System.out.print("Enter e: ");
        double e = input.nextDouble();
        System.out.print("Enter f: ");
        double f = input.nextDouble();

        LinearEquation linearEquation = new LinearEquation(a,b,c,d,e,f);

        if (linearEquation.isSolvable()) {
            System.out.println("The x value is " + linearEquation.getX() + " and the y value is " + linearEquation.getY());
        }
        else {
            System.out.println("The equation has no solution");
        }
    }
}
class LinearEquation {
    private double a;
    private double b;
    private double c;
    private double d;
    private double e;
    private double f;
    LinearEquation (double newA, double newB, double newC, double newD, double newE, double newF) {
        a = newA;
        b = newB;
        c = newC;
        d = newD;
        e = newE;
        f = newF;
    }
    public double getA(double a) {
        return this.a = a;
    }
    public double getB(double b) {
        return this.b = b;
    }
    public double getC(double c) {
        return this.c = c;
    }
    public double getD(double d) {
        return this.d = d;
    }
    public double getE(double e) {
        return this.e = e;
    }
    public double getF(double f) {
        return this.f = f;
    }
    boolean isSolvable() {
        return ((a * d) - (b * c)) != 0;
    }
    double getX() {
        return (((e * d) - (b * f))/((a * d) - (b * c)));
    }
    double getY() {
        return (((a * f) - (e * c))/((a * d) - (b * c)));
    }
}

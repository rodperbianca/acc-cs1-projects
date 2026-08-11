/* 1.7 (Approximate pi ) pi can be computed using the following formula:
  Write a program that displays the result of 4x(......) and 4x(.......) ( can't copy the formulas here) */

public class Pi {
    public static void main(String[] args) {
        System.out.println(4 * (1 - (1.0 / 3) + (1.0 / 5) - (1.0 / 7) + (1.0 / 9) - (1.0 / 11)));
        System.out.println(4 * (1 - (1.0 / 3) + (1.0 / 5) - (1.0 / 7) + (1.0 / 9) - (1.0 / 11) + (1.0 / 13)));
    }
}

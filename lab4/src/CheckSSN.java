/* Bianca Rodrigues Pereira
9/15/2025
Lab4 exercise 4.21
Write a program that prompts the user to enter a Social Security number in the format DDD-DD-DDDD,
where D is a digit. Your program should check whether the input is valid. */

import java.util.Scanner;
public class CheckSSN {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a SSN: ");
        String SSN_number = input.nextLine();
        int SSN_length = SSN_number.length();

//gotta try to not accept letters by separating the - and conc together and change to integer.
        if (SSN_length == 11) {
            if (SSN_number.charAt(3) == '-') {
                System.out.println(SSN_number + " is a valid social security number");
            } else if (SSN_number.charAt(6) == '-') {
                System.out.println(SSN_number + " is a valid social security number");
            } else {
                System.out.println(SSN_number + " is an invalid social security number");
            }
        }
        else {
            System.out.println(SSN_number + " is an invalid social security number");
        }

    }

}

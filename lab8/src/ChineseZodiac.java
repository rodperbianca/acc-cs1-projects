/* Bianca Rodrigues Pereira
10/16/2025
lab8 exercise 7.33
Simplify Listing 3.9 using an array of strings to store the animal names
prompts the user to enter a year and displays the animal for the year. */

import java.util.Scanner;
public class ChineseZodiac {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a year: ");
        int year = input.nextInt();

        String[] zodiacAnimal = {"monkey", "rooster", "dog", "pig", "rat", "ox", "tiger", "rabbit", "dragon", "snake", "horse", "sheep"};

        System.out.println("Chinese Zodiac: " + zodiacAnimal[year % 12]);
    }
}

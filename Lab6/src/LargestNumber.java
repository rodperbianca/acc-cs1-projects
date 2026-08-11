/* Bianca Rodrigues Pereira
29/9/2025
lab6 exercise 5.13
Find the largest n such that n^3 < 12000*/

public class LargestNumber {
    public static void main(String[] args) {
        int n = 1;
        while (Math.pow(n,3) < 12000) {
            n+= 1;
        }
        System.out.printf("The largest number such that to the cubic power is < 12000 is %d\n" , n - 1);
    }
}

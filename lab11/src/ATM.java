/* Bianca Pereira
11/04/2025
lab11 exercise 10.7
Using the Account class from 9.7 to simulate an ATM. Creating 10 accounts in an array with an initial amount of $100 */

import java.util.Scanner;
public class ATM {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[] id = {0, 1, 2, 3, 4, 5, 6, 7, 8, 9};
        Account balance = new Account();
        balance.setBalance(100);
        System.out.print("Enter an id: ");
        int i = input.nextInt();
        // NEED TO FIX: EACH CHANGE HAS TO BE TO THE SPECIFIC ID, ALSO NEED TO FIX TO NOT ACCEPT ID OTHER THAN [0,9]
        for (i = 0; id[i] == i;) {
            if (i == id[i]){
                System.out.print("Main Menu\n1: check balance\n2: withdraw\n3: deposit\n4: exit\nEnter your choice: ");
                int choice = input.nextInt();
                if (choice == 1) {
                    balance.setId(i);
                    System.out.println("The balance is " + balance.getBalance());
                }
                if (choice == 2) {
                    balance.setId(i);
                    System.out.print("Enter the amount you want to withdraw: ");
                    double amount = input.nextDouble();
                    balance.withdraw(amount);
                }
                if (choice == 3) {
                    balance.setId(i);
                    System.out.print("Enter the amount you want to deposit: ");
                    double amount = input.nextDouble();
                    balance.deposit(amount);
                }
                if (choice == 4) {
                    System.out.print("Enter an id: ");
                    i = input.nextInt();
                    balance.setId(i);
                }
            }
            else {
                System.out.print("Enter a correct id: ");
                i = input.nextInt();
                id[i] = i;
            }
        }
    }
}

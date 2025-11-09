package patternAdvanced;

import java.util.Scanner;

public class InvtHlfPyrmd {

    // Method to print half inverted pyramid
    public static void HlfInvertedPrmd(int n) {
        for (int i = 1; i <= n; i++) {
            // spaces
            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }
            // stars
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of rows: ");
        int n = sc.nextInt();

        HlfInvertedPrmd(n); // calling the method

        
    }
}


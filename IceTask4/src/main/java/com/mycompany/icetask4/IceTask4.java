
package com.mycompany.icetask4;

import java.util.Scanner;


public class IceTask4 {

    public static void main(String[] args) {
        // Create a Scanner object to read user input
        Scanner scanner = new Scanner(System.in);

        // Prompt the user to enter the height of the pyramid
        System.out.print("Enter the height of the pyramid: ");
        int height = scanner.nextInt();

        // Outer loop: controls each row of the pyramid
        for (int i = 1; i <= height; i++) {

            // Inner loop 1: prints the spaces before the asterisks
            for (int space = 1; space <= height - i; space++) {
                System.out.print(" ");
            }

            // Inner loop 2: prints the asterisks for each row
            // Each row i has (2*i - 1) asterisks
            for (int star = 1; star <= (2 * i - 1); star++) {
                System.out.print("*");
            }

            // Move to the next line after each row
            System.out.println();
        }

        // Close the scanner
        scanner.close();
    }

    }


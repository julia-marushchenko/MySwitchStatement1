/**
 *  Java program to demonstrate switch statement.
 */

package com.myswitchcase;

import java.util.Scanner;

/**
 *  Java program to demonstrate switch statement.
 */
public class Main {

    // Main method to start java program.
    public static void main(String[] args) {

        // Creating scanner to read number of month from console.
        Scanner scanner = new Scanner(System.in);

        // Reading value from console.
        int monthValue = scanner.nextInt();

        switch (monthValue) {
            case 1: System.out.println("January");
                break;
            case 2: System.out.println("February");
                break;
            case 3: System.out.println("March");
                break;
            case 4: System.out.println("April");
                break;
            case 5:System.out.println("May");
                break;
            case 6: System.out.println("June");
                break;
            case 7: System.out.println("July");
                break;
            case 8: System.out.println("August");
                break;
            case 9: System.out.println("September");
                break;
            case 10: System.out.println("October");
                break;
            case 11: System.out.println("November");
                break;
            case 12: System.out.println("December");
                break;

        }
    }
}
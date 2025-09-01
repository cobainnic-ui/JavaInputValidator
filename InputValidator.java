package utils;

import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * This class provides utility methods to validate user input.
 * It ensures that only valid integers are accepted from the console.
 * 
 * Author: Your Name
 * Date: 2025-09-01
 */
public class InputValidator {

    /**
     * Reads an integer from the console with validation.
     * If the user enters an invalid value, it will prompt again.
     *
     * @param message The message to display to the user
     * @return A valid integer entered by the user
     */
    public static int readValidInteger(String message) {
        Scanner scanner = new Scanner(System.in);
        int number;
        while (true) {
            try {
                System.out.print(message);
                number = scanner.nextInt();
                return number;
            } catch (InputMismatchException e) {
                System.out.println("Invalid input! Please enter a valid integer.");
                scanner.next(); // clear invalid input
            }
        }
    }

    /**
     * Main program to test the InputValidator class.
     * Demonstrates how the readValidInteger method works.
     */
    public static void main(String[] args) {
        int age = readValidInteger("Enter your age: ");
        System.out.println("You entered a valid age: " + age);

        int quantity = readValidInteger("Enter the number of items: ");
        System.out.println("You entered a valid quantity: " + quantity);
    }
}

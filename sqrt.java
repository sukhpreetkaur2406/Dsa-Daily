

import java.util.Scanner;

class Sqrt {
    public static void main(String[] args) {
        // Create a Scanner object for user input
        Scanner scanner = new Scanner(System.in);
        
        // Prompt the user for a number
        System.out.print("Enter a number to find its square root: ");
        double number = scanner.nextDouble();
        
        // Calculate the square root
        if (number >= 0) {
            double squareRoot = Math.sqrt(number);
            System.out.println("The square root of " + number + " is: " + squareRoot);
        } else {
            System.out.println("Error: Cannot compute the square root of a negative number.");
        }
        
        // Close the scanner
        scanner.close();
    }
}
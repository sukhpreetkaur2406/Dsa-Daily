import java.util.Scanner;

public class SquareRootCalculator {
    public static void main(String[] args) {
        // Create a scanner object for user input
        Scanner scanner = new Scanner(System.in);
        
        // Ask the user to input a number
        System.out.print("Enter a number: ");
        double number = scanner.nextDouble();
        
        // Calculate the square root using Math.sqrt()
        double squareRoot = Math.sqrt(number);
        
        // Display the result
        System.out.println("The square root of " + number + " is: " + squareRoot);
        
        // Close the scanner
        scanner.close();
    }
}
import java.util.Scanner;

public class Marks {
    public static void main(String[] args) {
        // Create a Scanner object for user input
        Scanner scanner = new Scanner(System.in);
        
        // Prompt the user for marks in 5 subjects
        System.out.print("Enter marks for Subject 1: ");
        double subject1 = scanner.nextDouble();
        
        System.out.print("Enter marks for Subject 2: ");
        double subject2 = scanner.nextDouble();
        
        System.out.print("Enter marks for Subject 3: ");
        double subject3 = scanner.nextDouble();
        
        System.out.print("Enter marks for Subject 4: ");
        double subject4 = scanner.nextDouble();
        
        System.out.print("Enter marks for Subject 5: ");
        double subject5 = scanner.nextDouble();
        
        // Calculate the total and average marks
        double totalMarks = subject1 + subject2 + subject3 + subject4 + subject5;
        double average = totalMarks / 5;
        double percentage = (totalMarks / 500) * 100;
        
        // Output the average, percentage, and determine the grade
        System.out.println("\nTotal Marks: " + totalMarks);
        System.out.println("Average Marks: " + average);
        System.out.println("Percentage: " + percentage + "%");
        
        // Determine the grade based on percentage
        if (percentage > 75) {
            System.out.println("Grade: Distinction");
        } else if (percentage >= 60 && percentage <= 74) {
            System.out.println("Grade: 1st Division");
        } else if (percentage >= 50 && percentage <= 59) {
            System.out.println("Grade: 2nd Division");
        } else if (percentage >= 40 && percentage <= 49) {
            System.out.println("Grade: 3rd Division");
        } else {
            System.out.println("Grade: Failed");
        }
        
        // Close the scanner
        scanner.close();
    }
}

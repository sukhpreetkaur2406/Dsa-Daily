import java.util.Scanner;

public class Whileloop2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Prompt user for input
        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        int temp = n;
        int reversenumber = 0;

        // Reverse the number
        while (temp > 0) {
            int lastdigit = temp % 10;
            reversenumber = reversenumber * 10 + lastdigit;
            temp /= 10;
        }

        // Display the result
        System.out.println("Input: " + n);
        System.out.println("Reversed: " + reversenumber);
        if (reversenumber == n) {
            System.out.println("Output: " + n + " is a palindrome.");
        } else {
            System.out.println("Output: " + n + " is not a palindrome.");
        }

        sc.close();
    }
}

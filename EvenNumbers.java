// Import the Scanner class for taking input from the user
import java.util.Scanner;

public class EvenNumbers {
    public static void main(String[] args) {
        
        // Create Scanner object to read input
        Scanner sc = new Scanner(System.in);
        
        // Create an array to store 20 integers
        int[] numbers = new int[20];
        
        // Ask the user to enter 20 numbers
        System.out.println("Enter 20 numbers:");
        
        // Loop to take 20 numbers from user
        for (int i = 0; i < 20; i++) {
            numbers[i] = sc.nextInt();  // Store each input number in the array
        }

        // Display even numbers
        System.out.println("Even numbers are:");
        
        // Loop through all numbers
        for (int i = 0; i < 20; i++) {
            // Check if number is even (divisible by 2)
            if (numbers[i] % 2 == 0) {
                // Print the even number
                System.out.print(numbers[i] + " ");
            }
        }

        // Close the scanner to avoid memory leak
        sc.close();
    }
}

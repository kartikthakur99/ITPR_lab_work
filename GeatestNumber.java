
import java.util.Scanner;

public class GreatestNumber {
    public static void main(String[] args) {
        
        // Create Scanner object to take input
        Scanner sc = new Scanner(System.in);
        
        // Declare an array to store 15 numbers
        int[] numbers = new int[15];
        
        // Ask the user to enter 15 numbers
        System.out.println("Enter 15 numbers:");
        
        // Take 15 inputs from the user
        for (int i = 0; i < 15; i++) {
            numbers[i] = sc.nextInt();
        }
        
        // Assume first number is the greatest
        int greatest = numbers[0];
        
        // Check all numbers to find the greatest one
        for (int i = 1; i < 15; i++) {
            if (numbers[i] > greatest) {
                greatest = numbers[i];  // Update greatest if a bigger number is found
            }
        }
        
        // Display the greatest number
        System.out.println("The greatest number is: " + greatest);
        
        // Close the scanner
        sc.close();
    }
}



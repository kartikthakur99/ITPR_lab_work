// Import Scanner class for taking user input
// Program to find HCF of two numbers using recursion
import java.util.Scanner;//importing scanner class for input

 public class HCFRecursion {

    // Recursive method to find HCF
     public static int hcf(int a, int b) {
        if (b == 0)   // base condition
            return a;
        else

            return hcf(b, a % b);  // recursive call
    }

   // main method 
    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int num1 = sc.nextInt();//reading user input

        System.out.print("Enter second number: ");
        int num2 = sc.nextInt();//reading user input

        int result = hcf(num1, num2);  // calling recursive function
        System.out.println("HCF of " + num1 + " and " + num2 + " is: " + result);

        sc.close();
    }
}

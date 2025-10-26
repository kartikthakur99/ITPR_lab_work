
import java.util.Scanner;
class FactorialCalculator {

//Recursive method for calculatin factorial
    public static int calculatorfactorial(int n) {
        if (n < 0) {
            return -1; //special case for negative number
        } else if (n == 0 || n == 1)// Base case
        {
            return 1;
        } else //induction or recursive case
        {
            return (n * calculatorfactorial(n - 1));
        }
    }

//main method
    public static void main(String[] args) {
        int num;// to store number
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter any number: ");
        num = sc.nextInt();//reading user input
        sc.close();

        // calculating factorial
        int fact = calculatorfactorial(num);
        if (fact==-1)
        {
            System.out.println("Factorial of negative number not possible");
        }
        else
    {
        System.out.println("Factorial: "+ fact);
    }
    }
}

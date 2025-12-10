package java_assessment;

import java.util.Scanner;

public class FactorialLoop {

    // Recursive method for factorial
    static int factorial(int n) {
        if (n == 0 || n == 1)
            return 1;
        else
            return n * factorial(n - 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String choice;

        do {
            System.out.print("Enter a number: ");
            int num = sc.nextInt();

            int result = factorial(num);
            System.out.println("Factorial of " + num + " is: " + result);

            // Ask if user wants to continue
            System.out.print("Do you want to check another number? (yes/no): ");
            choice = sc.next().toLowerCase();

        } while (choice.equals("yes"));

        System.out.println("Program ended. Thank you!");
        sc.close();
    }
}

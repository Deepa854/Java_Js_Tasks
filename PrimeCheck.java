package java_assessment;

import java.util.Scanner;

public class PrimeCheck {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        String choice;  // to store user's yes/no choice

        do {
            System.out.print("Enter a number: ");
            int num = sc.nextInt();

            boolean isPrime = true;

            if (num <= 1) {
                isPrime = false;
            } else {
                for (int i = 2; i <= num / 2; i++) {
                    if (num % i == 0) {
                        isPrime = false;
                        break;
                    }
                }
            }

            if (isPrime)
                System.out.println(num + " is a prime number.");
            else
                System.out.println(num + " is not a prime number.");

            // Ask if user wants to check another number
            System.out.print("Do you want to check another number? (yes/no): ");
            choice = sc.next().toLowerCase();

        } while (choice.equals("yes"));

        System.out.println("Program ended. Thank you!");
        sc.close();
    }
}

package java_assessment;

import java.util.Scanner;

public class ArraySum {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        String choice;

        do {
            System.out.print("Enter how many numbers you want in array: ");
            int size = sc.nextInt();

            int[] numbers = new int[size];
            int sum = 0;

            System.out.println("Enter " + size + " numbers:");

            for (int i = 0; i < size; i++) {
                numbers[i] = sc.nextInt();
                sum += numbers[i];
            }

            System.out.println("Sum of all elements: " + sum);

            sc.nextLine(); // clear leftover newline

            System.out.print("\nDo you want to check another array? (yes/no): ");
            choice = sc.nextLine().toLowerCase();

        } while (choice.equals("yes"));

        System.out.println("\nOkay, Thank you!");

        sc.close();
    }
}

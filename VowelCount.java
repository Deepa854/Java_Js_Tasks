package java_assessment;

import java.util.Scanner;

public class VowelCount {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String choice;  // to store user yes/no choice

        do {
            System.out.print("Enter a string: ");
            String str = sc.nextLine().toLowerCase();

            int count = 0;

            for (int i = 0; i < str.length(); i++) {
                char ch = str.charAt(i);
                if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                    count++;
                }
            }

            System.out.println("Number of vowels: " + count);

            // asking user if they want to check again
            System.out.print("\nDo you want to check another string? (yes/no): ");
            choice = sc.nextLine().toLowerCase();

        } while (choice.equals("yes"));

        System.out.println("\nOkay, thank you! Have a nice day 😊");

        sc.close();
    }
}

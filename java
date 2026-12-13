import java.util.Scanner;

public class NumberSum {
    public static void main(String[] args) {
        // Print a welcome message
        System.out.println("Hello, World!");

        // Create a Scanner to read user input
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a positive number: ");
        int limit = scanner.nextInt();

        // Calculate the sum from 1 to the entered number
        int sum = 0;
        for (int i = 1; i <= limit; i++) {
            sum += i;
        }

        System.out.println("The sum of numbers from 1 to " + limit + " is: " + sum);
        scanner.close();
    }

// dev 2 is adeed his code public class Main {
    public static void main(String[] args) {
        for (int i = 1; i <= 10; i++) {
            System.out.print(i + " ");
        }
    }
}




//adding new feature for application //

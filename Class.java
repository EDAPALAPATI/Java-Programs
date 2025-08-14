import java.util.Scanner;

public class Class {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Enter the number of integers you want to input:");
        int n = scanner.nextInt();  // This line reads an integer value from the user and stores it in the variable 'n'
        
        int[] numbers = new int[n];
        
        System.out.println("Enter " + n + " integers:");
        for (int i = 0; i < n; i++) {
            numbers[i] = scanner.nextInt();  // Reads each integer input from the user and stores it in the array
        }
        
        System.out.println("You entered:");
        for (int number : numbers) {
            System.out.println(number);  // Prints each integer entered by the user
        }
        
        scanner.close();  // Closes the scanner to free up resources
    }
}

import java.util.Scanner;

public class HappyNumber {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a number to check if it's a Happy Number: ");
        int num = scanner.nextInt();

        if (num < 1 || num > 1000) {
            System.out.println("Please enter a number between 1 and 1000.");
            scanner.close();
            return;
        }

        int originalNum = num;
        
        while (num != 1 && num != 4) {
            int sum = 0;

            while (num > 0) {
                int digit = num % 10;
                sum += Math.pow(digit, 2);
                num /= 10;
            }

            num = sum;
        }

        if (num == 1) {
            System.out.println(originalNum + " is a Happy Number");
        } else {
            System.out.println(originalNum + " is Not a Happy Number");
        }

        scanner.close();
    }
}

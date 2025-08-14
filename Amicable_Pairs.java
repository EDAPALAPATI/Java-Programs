public class Amicable_Pairs {
    public static void main(String[] args) {
        // Hardcoded values for the two numbers
        int num1 = 220;
        int num2 = 284;

        int sum1 = 1; // 1 is a divisor of all numbers
        for (int i = 2; i <= num1 / 2; i++) {
            if (num1 % i == 0) {
                sum1 += i;
            }
        }

        int sum2 = 1; // 1 is a divisor of all numbers
        for (int i = 2; i <= num2 / 2; i++) {
            if (num2 % i == 0) {
                sum2 += i;
            }
        }

        if (sum1 == num2 && sum2 == num1) {
            System.out.println("(" + num1 + ", " + num2 + ") are amicable pairs.");
        } else {
            System.out.println("(" + num1 + ", " + num2 + ") are not amicable pairs.");
        }
    }
}

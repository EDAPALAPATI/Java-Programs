import java.util.Scanner;

public class DeficientNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt(), sum = 1, sqrt = (int) Math.sqrt(num);

        for (int i = 2; i <= sqrt; i++) 
            if (num % i == 0) 
                sum += i + (i == num / i ? 0 : num / i);

        System.out.println(sum < num ? "Deficient Number" : "Not a Deficient Number");
    }
}

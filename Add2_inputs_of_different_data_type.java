import java.util.Scanner;
public class Add2_inputs_of_different_data_type {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double num1 = sc.nextDouble();
        int num2 = sc.nextInt();
        double num3 = num1 + num2;
        System.out.println("Sum of two numbers: " + num3);
}
}
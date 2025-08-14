import java.util.Scanner;
public class Array_ReverseNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of elements in the array: ");
        int count = sc.nextInt();
        int[] arr = new int[count];
        for (int i = 0; i < count; i++) {
            arr[i] = sc.nextInt();
    }
    for (int i = count-1; i >= 0; i--) {
        System.out.print(arr[i] + " ");
        
    }
}

}

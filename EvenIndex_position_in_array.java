import java.util.Scanner;
public class EvenIndex_position_in_array {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int count = sc.nextInt();
        int[] arr = new int[count];
        for(int i=0;i<count;i++){
            arr[i]=sc.nextInt();
        }
        for(int i=0;i<count;i+=2){
            System.out.print(arr[i]+" ");
        }
    }
}

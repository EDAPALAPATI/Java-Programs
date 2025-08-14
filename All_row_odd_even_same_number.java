import java.util.Scanner;
public class All_row_odd_even_same_number{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int odd=1,even=2;
        for(int row=1;row<=n;row++){
            odd=1;
            even=2;
            for(int col=1;col<=row;col++){
                if(row%2==0){
                    System.out.print(even+" ");
                    even+=2;
        }
        else{
            System.out.print(odd+" ");
            odd+=2;
        }
    }
        System.out.println();
        }
    }
}
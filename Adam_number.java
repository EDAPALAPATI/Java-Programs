import java.util.Scanner;
public class Adam_number {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n1 = sc.nextInt();
        int temp=n1,rev1=0,rev2=0;
        int sq1 = n1*n1;
        while(sq1!=0){
            rev1 = rev1*10+sq1%10;
            sq1 = sq1/10;
        }
        while(n1!=0){
            rev2 = rev2*10+n1%10;
            n1 = n1/10;
        }
        int sq2 = rev2*rev2;
        if(rev1==sq2){
            System.out.println("Adam Number");
        }
        else{
            System.out.println("Not Adam Number");
        }
    }
}
//enter output at terminal as "12"
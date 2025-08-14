import java.lang.*;
import java.util.Scanner;

public class Arm_strong_num {
    public static void main(String[] args) {
        int fact = 1,count = 0;
        double sum = 0.0;
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int temp = a;
        while(a!=0){
            count++;
            a=a/10;
        }
        a=temp;
        while(a!=0){
            int rem=a%10;
            sum=sum+Math.pow(rem,count);
            a=a/10;
        }
        if(temp==(int)sum){
            System.out.println("Armstrong number");
        }
        else{
            System.out.println("Not Armstrong number");
        }
    }
}
//enter output in terminal "153"
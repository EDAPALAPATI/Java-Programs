import java.util.Arrays;
public class ArrayRightRotate {
    public static void main(String[] args) {
        int[] num={1,2,3,4,5,6};
        int n=2;
        for (int i=0; i<n; i++) {
            int j,lastElement;
            lastElement=num[num.length-1];
            for (j=num.length-1; j>0; j--) {
                num[j]=num[j-1];
            }
            num[j]=lastElement;
        }
        System.out.println(Arrays.toString(num));
    }
}

public class ArrayLeftRotate {
    public static void main(String[] args) {
        int[] num={1,2,3,4,5,6};
        int n=2;
        for (int i=0; i<n; i++) {
            int j,firstElement;
            firstElement=num[0];
            for (j=0; j<num.length-1; j++) {
                num[j]=num[j+1];
            }
            num[j]=firstElement;
        }
        System.out.println("Array after" +n+ "rotations is:");
        for (int i=0; i<num.length; i++) {
            System.out.print(num[i]+" ");
        }
    }
}

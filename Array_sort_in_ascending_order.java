import java.util.*;
public class Array_sort_in_ascending_order {
    public static void main(String[] args) {
        int[] array = {12,6,15,14,8,1};
        System.out.println("Original Array is:");
        for(int i=0;i<array.length;i++) {
            System.out.print(array[i] + " ");
        }
        System.out.println(array[array.length-1]);
        System.out.println(" ");
        int temp=0;
        for(int i=0;i<array.length;i++) {
            for(int j=i+1;j<array.length;j++) {
                if(array[i]>array[j]) {
                    temp = array[i];
                    array[i] = array[j];
                    array[j] = temp;
                }
            }
        }
        System.out.println("Array in ascending order is:");
        System.out.println(Arrays.toString(array));
        
    }
}

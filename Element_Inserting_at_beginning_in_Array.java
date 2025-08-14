public class Element_Inserting_at_beginning_in_Array {
    static void insertAtBeginning(int[] arr1, int size,int x) {
        for (int i = size; i >0; i--) {
            arr1[i]=arr1[i - 1];
        }
        arr1[0] = x;
    }
    public static void main(String[] args) {
        int[] arr = new int[10];
        int size = 5;
        arr[0] = 10;
        arr[1] = 5;
        arr[2] = 16;
        arr[3] = 19;
        arr[4] = 1;
        insertAtBeginning(arr, size, 38);
        size++;
        for (int i = 0; i < size; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
public class Binary_Search_Algo{
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        int index1 = binarySearch(arr, 5);
        int index2 = binarySearch(arr, 11);
        int index3 = binarySearch(arr, 1);
        System.out.println(index1); 
        System.out.println(index2);
        System.out.println(index3); 
    }
    public static int binarySearch(int[] arr, int target) {
        int s = 0;
        int e = arr.length - 1;
        //int mid = (s+e) / 2;
        int mid = s + (e - s) / 2; // To avoid overflow, can be used instead of mid = (s + e) / 2

        while (s <= e) {
            if(arr[mid] == target) {
                return mid; // Target found
            }
            else if(arr[mid]<target){
                s = mid + 1; // Search in the right half
            }
            else{
                e = mid - 1; // Search in the left half
            }
            //mid = (s + e) / 2; // Update mid
            mid = s + (e - s) / 2; // To avoid overflow
        }
        return -1; // Target not found
    }
}
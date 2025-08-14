public class Binary_Search {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        int target = 5;
        int result = binarySearch(arr, target, 0, arr.length - 1);
        if(result != -1) {
            System.out.println("Element is present at index " + result);
            
        } else {
            System.out.println("Element is not present in array");
            }
            }
            public static int binarySearch(int[] arr, int target, int low, int high) {
                int steps=0;
                while (low <= high) {
                    steps++;
                    int mid = (low + high) / 2;
                    if (arr[mid] == target) {
                        System.out.println("Number of comparisons made: "+steps);
                        return mid;
                    } else if (arr[mid] < target) {
                        low = mid + 1;
                    } else {
                        high = mid - 1;
                    }
                
                    }
                    System.out.println("Number of comparisons made: "+steps);
                    return -1;
                    }

}

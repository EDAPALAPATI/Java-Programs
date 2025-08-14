class Binary_Search_Recursion{
    static int recursiveBinarySearch(int arr[], int start, int end, int key) {
        if (start > end) {
            return -1;
        }
        int mid = start + (end - start) / 2;
        if (arr[mid] == key) {
            return mid;
        } else if (arr[mid] < key) {
            return recursiveBinarySearch(arr, mid + 1, end, key);
        }
            else {
                return recursiveBinarySearch(arr,start, mid - 1, key);
            }
        }
    public static void main(String [] args) {
    int[] arr = {2, 3, 4, 10, 40,58,78,69, 90};
    int ind1 = recursiveBinarySearch(arr, 0, arr.length - 1, 10);
    int ind2 = recursiveBinarySearch(arr, 0, arr.length - 1, 58);
    int ind3 = recursiveBinarySearch(arr, 0, arr.length - 1, 100);
    System.out.println(ind1);
    System.out.println(ind2);
    System.out.println(ind3);
        }
    }




            
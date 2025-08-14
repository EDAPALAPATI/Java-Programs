public class Binary_0_1_in_right_angled_triangle {
    public static void main(String[] args) {
        int n = 100; // Number of rows
        int sum = 0;// Variable to hold the sum of row and column indices
        // Row Iteration
        for (int i = 1; i <= n; i++) {
            // Column Iteration
            for (int j = 1; j <= i; j++) {
                // Print 1 if the sum of row and column indices is even, else print 0
                sum=i+j;
                if ((i + j) % 2 == 0) {
                    System.out.print("1 ");
                } else {
                    System.out.print("0 ");
                }
            }
            System.out.println(); // Move to the next line after each row
        }
    }
}
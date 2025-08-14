public class Binary_number_0_and_1_only_one_number_same_in_one_row {
    public static void main(String[] args) {
        for (int i = 1; i <=4;i++) {
            for (int j = 0; j < 4; j++) {
                if(i%2==0){
                    System.out.print("1 ");
                }
                else{
                    System.out.print("0 ");
                }
            }
            System.out.println("");
    }
}
}

/*
output
0 0 0 0
1 1 1 1
0 0 0 0
1 1 1 1
 */
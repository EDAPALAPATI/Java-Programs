public class Count_of_digits
{
    public static void main(String[] args) {
        int count = 0 , n = 145378;
        while(n!=0){
            count++;
            n = n/10;
        }
        System.out.println(count);
    }
}

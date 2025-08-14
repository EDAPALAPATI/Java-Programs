import java.util.Scanner;
public class Five_subject_marks_total_average_grading {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);     
        double sub1 = sc.nextDouble();
        double sub2 = sc.nextDouble();
        double sub3 = sc.nextDouble();
        double sub4 = sc.nextDouble();
        double sub5 = sc.nextDouble();
        double total = (int) (sub1 + sub2 + sub3 + sub4 + sub5);
        double average = total / 5;
        if (average >= 90 && average <=100) {
            System.out.println("Grade: A");
        } 
        else if (average >= 80 && average < 90) {
            System.out.println("Grade: B");
            }
            else{
                System.out.println("Fail");
            }
    }
}
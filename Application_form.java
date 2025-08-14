class  New{
    int roll_number;
    String name;
    public void hello() {
    System.out.println("Welcome"+name);
}
}
public class Application_form{
    public static void main(String[] args){
        New Student_1 = new New();
        Student_1.name = "Sravan";
        Student_1.roll_number = 1;
        System.out.println(Student_1.roll_number);
        Student_1.hello();
        New Student_2 = new New();
        Student_2.name = "Anjan";
        Student_2.roll_number = 2;
        System.out.println(Student_2.roll_number);
        Student_2.hello();
    }
}

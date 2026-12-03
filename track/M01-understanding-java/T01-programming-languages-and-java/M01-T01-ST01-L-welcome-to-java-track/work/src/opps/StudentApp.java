package opps;

public class StudentApp {
    public static void main(String[] args) {
        Student s1 = new Student();
        s1.roll = 12;
        s1.Name = "Raja";
        System.out.println(s1.roll);
        System.out.println(s1.Name);
        s1.run();

    }
}
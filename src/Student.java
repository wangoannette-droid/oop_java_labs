package src;
public class Student {
   static String name;
   static String course;
    public  class Main {
        public static void main(String[] args) {
            new Student ();
            Student.name="Ada";
            Student.course="Computer Science";
            System.out.println("Student.name: " + Student.name);
            System.out.println("Student.course: " + Student.course);
        }
    }
}

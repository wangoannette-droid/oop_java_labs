public class student {
    String studentName;
    int studentId;
    int gpa;
    public student(String studentName, int studentId, int gpa) {
        this.studentName = studentName;
        this.studentId = studentId;
        this.gpa = gpa;
    }
    public void displayInfo() {
        System.out.println("Student Name: " + studentName);
        System.out.println("Student ID: " + studentId);
        System.out.println("GPA: " + gpa);
    }
    public static void main(String[] args) {
        student student1 = new student("John Doe", 12345, 3);
        student1.displayInfo();

        student student2 = new student("Jane Smith", 67890, 4);
        student2.displayInfo();
    }
}

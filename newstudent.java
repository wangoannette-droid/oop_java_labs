public class newstudent {
        String name;
        int age;

        public newstudent(String name, int age) {
            this.name = name;
            this.age = age;
        }
        public void displayInfo() {
            System.out.println("Name: " + name);
            System.out.println("Age: " + age);
    }
    public static void main(String[] args) {
        newstudent student1 = new newstudent("Alice", 20);
        student1.displayInfo();

        newstudent student2 = new newstudent("Bob", 22);
        student2.displayInfo();
    }
}

class StudentRegistration {
    int studentId;
    String name;
    static int totalStudents = 0;

    StudentRegistration(int studentId, String name) {
        this.studentId = studentId;
        this.name = name;
        totalStudents++;
    }

    void display() {
        System.out.println("Student ID: " + studentId);
        System.out.println("Name: " + name);
        System.out.println();
    }

    static void displayTotal() {
        System.out.println("Total Students: " + totalStudents);
    }

    public static void main(String[] args) {
        StudentRegistration s1 = new StudentRegistration(101, "Arun");
        StudentRegistration s2 = new StudentRegistration(102, "Bala");
        StudentRegistration s3 = new StudentRegistration(103, "Charan");
        StudentRegistration s4 = new StudentRegistration(104, "Deepak");

        s1.display();
        s2.display();
        s3.display();
        s4.display();
        StudentRegistration.displayTotal();
    }
}

class Student {
    private int rollNo;
    private String name;
    private String course;
    private double fees;
    private String email;

    // Helper method to generate default email in one central place
    private static String generateDefaultEmail(String name, int rollNo) {
        String cleanName = (name != null) ? name.trim().toLowerCase().replaceAll("\\s+", ".") : "student";
        return cleanName + "." + rollNo + "@university.edu";
    }

    // 1. Overloaded Constructor: (rollNo, name) -> chains to 3-arg constructor
    public Student(int rollNo, String name) {
        this(rollNo, name, "General");
    }

    // 2. Overloaded Constructor: (rollNo, name, course) -> chains to 4-arg constructor
    public Student(int rollNo, String name, String course) {
        this(rollNo, name, course, 50000.0);
    }

    // 3. Overloaded Constructor: (rollNo, name, course, fees) -> chains to 5-arg constructor
    public Student(int rollNo, String name, String course, double fees) {
        this(rollNo, name, course, fees, generateDefaultEmail(name, rollNo));
    }

    // 4. Primary Master Constructor: All five parameters (Single source of initialization)
    public Student(int rollNo, String name, String course, double fees, String email) {
        this.rollNo = rollNo;
        this.name = name;
        this.course = course;
        this.fees = fees;
        this.email = email;
    }

    // 5. Copy Constructor (creates an independent copy of another Student)
    public Student(Student other) {
        this(other.rollNo, other.name, other.course, other.fees, other.email);
    }

    // Setters to modify fields later and prove copy independence
    public void setCourse(String course) {
        this.course = course;
    }

    public void setFees(double fees) {
        this.fees = fees;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    // Display student details cleanly
    public void display() {
        System.out.printf("Roll No: %-4d | Name: %-15s | Course: %-16s | Fees: $%-9.2f | Email: %s%n",
                rollNo, name, course, fees, email);
    }
}

public class StudentRecordSystem {
    public static void main(String[] args) {
        System.out.println("=== Student Records (Created with Overloaded Constructors) ===");

        // 1. Using (rollNo, name) -> gets default course, fees, and auto-generated email
        Student s1 = new Student(101, "Aarav Sharma");

        // 2. Using (rollNo, name, course) -> gets default fees and auto-generated email
        Student s2 = new Student(102, "Priya Nair", "Computer Science");

        // 3. Using (rollNo, name, course, fees) -> gets auto-generated email
        Student s3 = new Student(103, "Rohan Verma", "Data Science", 65000.0);

        // 4. Using all five fields (rollNo, name, course, fees, email)
        Student s4 = new Student(104, "Ananya Iyer", "Mechanical Eng", 58000.0, "ananya.custom@gmail.com");

        // 5. Using the Copy Constructor (cloning s2)
        Student s5 = new Student(s2);

        s1.display();
        s2.display();
        s3.display();
        s4.display();
        s5.display();

        System.out.println("\n=== Proving Copy Independence ===");
        System.out.println("Modifying original student s2 (Priya Nair) course, fees, and email...");

        s2.setCourse("Artificial Intelligence");
        s2.setFees(72000.0);
        s2.setEmail("priya.ai@university.edu");

        System.out.print("Original (s2) after edit : ");
        s2.display();

        System.out.print("Copied   (s5) unchanged  : ");
        s5.display();
    }
}
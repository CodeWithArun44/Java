class Person {
    protected String name;
    protected int age;

    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

class Student extends Person {
    protected int rollNumber;
    protected String department;

    Student(String name, int age, int rollNumber, String department) {
        super(name, age);
        this.rollNumber = rollNumber;
        this.department = department;
    }

    @Override
    void display() {
        super.display();
        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Department: " + department);
    }
}

class GraduateStudent extends Student {
    private double cgpa;
    private String thesisTitle;

    GraduateStudent(String name, int age, int rollNumber, String department,
                    double cgpa, String thesisTitle) {
        super(name, age, rollNumber, department);
        this.cgpa = cgpa;
        this.thesisTitle = thesisTitle;
    }

    String getResult() {
        if (cgpa >= 8.5) return "Distinction";
        if (cgpa >= 7.0) return "First Class";
        return "Pass";
    }

    @Override
    void display() {
        super.display();
        System.out.println("CGPA: " + cgpa);
        System.out.println("Thesis Title: " + thesisTitle);
        System.out.println("Result: " + getResult());
    }
}

public class Q4_StudentResultSystem {
    public static void main(String[] args) {
        GraduateStudent[] students = {
            new GraduateStudent("Anu", 22, 1, "CSE", 9.1, "Artificial Intelligence"),
            new GraduateStudent("Bala", 23, 2, "IT", 7.8, "Cloud Computing"),
            new GraduateStudent("Charan", 22, 3, "ECE", 6.5, "Embedded Systems")
        };

        for (GraduateStudent student : students) {
            System.out.println("\\n--- Student Result ---");
            student.display();
        }
    }
}

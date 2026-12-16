class Institution {
    protected String name;
    protected String location;

    Institution(String name, String location) {
        this.name = name;
        this.location = location;
        System.out.println("Institution constructed");
    }

    void cleanup() {
        System.out.println("Institution cleaned up");
    }
}

class College extends Institution {
    protected String affiliatedUniversity;
    protected int numberOfDepartments;

    College(String name, String location, String affiliatedUniversity,
            int numberOfDepartments) {
        super(name, location);
        this.affiliatedUniversity = affiliatedUniversity;
        this.numberOfDepartments = numberOfDepartments;
        System.out.println("College constructed");
    }

    @Override
    void cleanup() {
        System.out.println("College cleaned up");
        super.cleanup();
    }
}

class Department extends College {
    private String departmentName;
    private String hod;

    Department(String name, String location, String affiliatedUniversity,
               int numberOfDepartments, String departmentName, String hod) {
        super(name, location, affiliatedUniversity, numberOfDepartments);
        this.departmentName = departmentName;
        this.hod = hod;
        System.out.println("Department constructed");
    }

    void display() {
        System.out.println("Institution: " + name);
        System.out.println("Location: " + location);
        System.out.println("Affiliated University: " + affiliatedUniversity);
        System.out.println("Number of Departments: " + numberOfDepartments);
        System.out.println("Department: " + departmentName);
        System.out.println("HOD: " + hod);
    }

    @Override
    void cleanup() {
        System.out.println("Department cleaned up");
        super.cleanup();
    }
}

public class Q6_UniversityHierarchy {
    public static void main(String[] args) {
        Department department = new Department(
            "ABC Institution", "Chennai", "Anna University",
            8, "Computer Science", "Dr. Kumar"
        );

        department.display();
        System.out.println("\\nCleanup:");
        department.cleanup();
    }
}

// Comment: Construction proceeds from superclass to subclass so parent
// fields are ready first. Cleanup is called in reverse order so subclass
// resources can be released before the resources of their parent classes.

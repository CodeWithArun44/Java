class Employee {
    protected int id;
    protected String name;
    protected double basicSalary;

    Employee() {
        this(0, "Not assigned", 0.0);
    }

    Employee(int id, String name, double basicSalary) {
        this.id = id;
        this.name = name;
        this.basicSalary = basicSalary;
    }

    void display() {
        System.out.println("Employee ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Basic Salary: " + basicSalary);
    }
}

class Manager extends Employee {
    private double bonusPercentage;
    private int teamSize;

    Manager() {
        super();
        bonusPercentage = 0.0;
        teamSize = 0;
    }

    Manager(int id, String name, double basicSalary,
            double bonusPercentage, int teamSize) {
        super(id, name, basicSalary);
        this.bonusPercentage = bonusPercentage;
        this.teamSize = teamSize;
    }

    double totalSalary() {
        return basicSalary + (basicSalary * bonusPercentage / 100);
    }

    @Override
    void display() {
        super.display();
        System.out.println("Bonus Percentage: " + bonusPercentage + "%");
        System.out.println("Team Size: " + teamSize);
        System.out.println("Total Salary: " + totalSalary());
    }
}

public class Q1_EmployeePayroll {
    public static void main(String[] args) {
        Manager fullDetails = new Manager(101, "Arun", 50000, 20, 8);
        Manager placeholder = new Manager();

        System.out.println("Manager with full details:");
        fullDetails.display();

        System.out.println("\\nManager registered without details:");
        placeholder.display();
    }
}

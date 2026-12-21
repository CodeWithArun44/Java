abstract class Employee {
    final int employeeId;
    String name;

    Employee(int employeeId, String name) {
        this.employeeId = employeeId;
        this.name = name;
    }

    abstract double calculateSalary();

    void displayDetails() {
        System.out.println("ID: " + employeeId);
        System.out.println("Name: " + name);
        System.out.println("Salary: " + calculateSalary());
    }
}

class TeachingStaff extends Employee {
    double basicSalary;
    double allowance;

    TeachingStaff(int id, String name, double basicSalary, double allowance) {
        super(id, name);
        this.basicSalary = basicSalary;
        this.allowance = allowance;
    }

    double calculateSalary() {
        return basicSalary + allowance;
    }
}

class AdministrativeStaff extends Employee {
    double monthlySalary;
    double bonus;

    AdministrativeStaff(int id, String name, double monthlySalary, double bonus) {
        super(id, name);
        this.monthlySalary = monthlySalary;
        this.bonus = bonus;
    }

    double calculateSalary() {
        return monthlySalary + bonus;
    }
}

public class UniversityEmployeeManagement {
    public static void main(String[] args) {
        Employee e1 = new TeachingStaff(101, "Arun", 30000, 5000);
        Employee e2 = new AdministrativeStaff(102, "Bala", 25000, 3000);

        e1.displayDetails();
        System.out.println();
        e2.displayDetails();
    }
}

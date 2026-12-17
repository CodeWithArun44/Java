class EmployeePayroll {
    int employeeId;
    String name;
    double salary;
    static int nextId = 1001;
    static int totalEmployees = 0;

    EmployeePayroll(String name, double salary) {
        this.employeeId = nextId++;
        this.name = name;
        this.salary = salary;
        totalEmployees++;
    }

    void display() {
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
        System.out.println();
    }

    public static void main(String[] args) {
        EmployeePayroll e1 = new EmployeePayroll("Arun", 25000);
        EmployeePayroll e2 = new EmployeePayroll("Bala", 28000);
        EmployeePayroll e3 = new EmployeePayroll("Charan", 30000);
        EmployeePayroll e4 = new EmployeePayroll("Deepak", 32000);
        EmployeePayroll e5 = new EmployeePayroll("Ezhil", 35000);

        e1.display();
        e2.display();
        e3.display();
        e4.display();
        e5.display();

        System.out.println("Total Employees: " + EmployeePayroll.totalEmployees);
    }
}

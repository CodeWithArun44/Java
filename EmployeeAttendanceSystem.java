abstract class Attendance {
    final String policyCode;
    int daysPresent;
    int totalDays;
    double dailySalary;

    Attendance(String policyCode, int daysPresent, int totalDays, double dailySalary) {
        this.policyCode = policyCode;
        this.daysPresent = daysPresent;
        this.totalDays = totalDays;
        this.dailySalary = dailySalary;
    }

    abstract double calculateDeduction();

    void recordAttendance() {
        System.out.println("Attendance recorded: " + daysPresent + "/" + totalDays);
    }

    void generateReport() {
        System.out.println("Policy Code: " + policyCode);
        System.out.println("Salary Deduction: " + calculateDeduction());
    }
}

class PermanentEmployee extends Attendance {
    PermanentEmployee(String code, int present, int total, double salary) {
        super(code, present, total, salary);
    }

    double calculateDeduction() {
        return (totalDays - daysPresent) * dailySalary;
    }
}

class ContractEmployee extends Attendance {
    ContractEmployee(String code, int present, int total, double salary) {
        super(code, present, total, salary);
    }

    double calculateDeduction() {
        return (totalDays - daysPresent) * dailySalary * 1.5;
    }
}

public class EmployeeAttendanceSystem {
    public static void main(String[] args) {
        Attendance a1 = new PermanentEmployee("P01", 24, 26, 1000);
        Attendance a2 = new ContractEmployee("C01", 22, 26, 800);

        a1.recordAttendance();
        a1.generateReport();

        System.out.println();
        a2.recordAttendance();
        a2.generateReport();
    }
}

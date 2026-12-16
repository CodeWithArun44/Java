abstract class Staff {
    protected int id;
    protected String name;
    protected double salary;

    Staff(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    abstract double calculatePay();

    void displayPay() {
        System.out.println(getClass().getSimpleName() + " - " + name
            + " (ID: " + id + ") : " + calculatePay());
    }
}

class Doctor extends Staff {
    private String specialization;
    private double consultationFee;

    Doctor(int id, String name, double salary, String specialization,
           double consultationFee) {
        super(id, name, salary);
        this.specialization = specialization;
        this.consultationFee = consultationFee;
    }

    @Override
    double calculatePay() {
        int patientsSeen = 20;
        return salary + consultationFee * patientsSeen;
    }
}

class Nurse extends Staff {
    private String shift;
    private int wardNumber;

    Nurse(int id, String name, double salary, String shift, int wardNumber) {
        super(id, name, salary);
        this.shift = shift;
        this.wardNumber = wardNumber;
    }

    @Override
    double calculatePay() {
        double nightAllowance = shift.equalsIgnoreCase("night") ? 2000 : 0;
        return salary + nightAllowance;
    }
}

class Technician extends Staff {
    private String labName;
    private int certifications;

    Technician(int id, String name, double salary, String labName,
               int certifications) {
        super(id, name, salary);
        this.labName = labName;
        this.certifications = certifications;
    }

    @Override
    double calculatePay() {
        double certificationBonus = certifications * 500;
        return salary + certificationBonus;
    }
}

public class Q8_HospitalStaffManagement {
    public static void main(String[] args) {
        Staff[] staffMembers = {
            new Doctor(1, "Dr. Ravi", 60000, "Cardiology", 300),
            new Nurse(2, "Priya", 30000, "Night", 4),
            new Technician(3, "Kiran", 28000, "Pathology", 3)
        };

        System.out.println("HOSPITAL PAYROLL REPORT");
        for (Staff staff : staffMembers) {
            staff.displayPay();
        }
    }
}

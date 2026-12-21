abstract class Patient {
    final int patientId;
    String name;

    Patient(int patientId, String name) {
        this.patientId = patientId;
        this.name = name;
    }

    abstract double calculateCharge();

    void displayRecord() {
        System.out.println("Patient ID: " + patientId);
        System.out.println("Name: " + name);
        System.out.println("Treatment Charge: " + calculateCharge());
    }
}

class Inpatient extends Patient {
    int days;
    double dailyCharge;

    Inpatient(int id, String name, int days, double dailyCharge) {
        super(id, name);
        this.days = days;
        this.dailyCharge = dailyCharge;
    }

    double calculateCharge() {
        return days * dailyCharge;
    }
}

class Outpatient extends Patient {
    double consultationFee;
    double medicineFee;

    Outpatient(int id, String name, double consultationFee, double medicineFee) {
        super(id, name);
        this.consultationFee = consultationFee;
        this.medicineFee = medicineFee;
    }

    double calculateCharge() {
        return consultationFee + medicineFee;
    }
}

public class HospitalPatientManagement {
    public static void main(String[] args) {
        Patient p1 = new Inpatient(201, "Kumar", 3, 2000);
        Patient p2 = new Outpatient(202, "Ravi", 500, 300);

        p1.displayRecord();
        System.out.println();
        p2.displayRecord();
    }
}

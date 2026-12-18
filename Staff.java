public class Staff {

    int id;
    String name;
    double salary;
    String role;

    String specialization;
    double consultationFee;
    int patientsSeen;

    String shift;
    int wardNumber;

    String labName;
    int certifications;

    // Doctor constructor
    Staff(int id, String name, double salary,
          String specialization, double consultationFee,
          int patientsSeen) {

        this.id = id;
        this.name = name;
        this.salary = salary;
        this.role = "Doctor";
        this.specialization = specialization;
        this.consultationFee = consultationFee;
        this.patientsSeen = patientsSeen;
    }

    // Nurse constructor
    Staff(int id, String name, double salary,
          String shift, int wardNumber) {

        this.id = id;
        this.name = name;
        this.salary = salary;
        this.role = "Nurse";
        this.shift = shift;
        this.wardNumber = wardNumber;
    }

    // Technician constructor
    Staff(int id, String name, double salary,
          String labName, int certifications) {

        this.id = id;
        this.name = name;
        this.salary = salary;
        this.role = "Technician";
        this.labName = labName;
        this.certifications = certifications;
    }

    // Calculate salary
    double calculateSalary() {

        if (role.equals("Doctor")) {
            return salary + (consultationFee * patientsSeen);
        }
        else if (role.equals("Nurse")) {
            if (shift.equalsIgnoreCase("Night")) {
                return salary + 1000;
            }
            return salary;
        }
        else {
            return salary + (certifications * 500);
        }
    }

    void display() {

        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Role: " + role);
        System.out.println("Basic Salary: " + salary);

        if (role.equals("Doctor")) {
            System.out.println("Specialization: " + specialization);
            System.out.println("Consultation Fee: " + consultationFee);
            System.out.println("Patients Seen: " + patientsSeen);
        }
        else if (role.equals("Nurse")) {
            System.out.println("Shift: " + shift);
            System.out.println("Ward Number: " + wardNumber);
        }
        else {
            System.out.println("Lab Name: " + labName);
            System.out.println("Certifications: " + certifications);
        }

        System.out.println("Total Salary: " + calculateSalary());
        System.out.println("--------------------------");
    }

    public static void main(String[] args) {

        Staff s1 = new Staff(
            101, "Ravi", 50000,
            "Cardiology", 500, 20
        );

        Staff s2 = new Staff(
            102, "Priya", 30000,
            "Night", 5
        );

        Staff s3 = new Staff(
            103, "Arun", 25000,
            "Blood Lab", 2
        );

        Staff[] staffList = {s1, s2, s3};

        double totalPayroll = 0;

        System.out.println("HOSPITAL PAYROLL REPORT");
        System.out.println("==========================");

        for (Staff s : staffList) {
            s.display();
            totalPayroll += s.calculateSalary();
        }

        System.out.println("Total Hospital Payroll: " + totalPayroll);
    }
}
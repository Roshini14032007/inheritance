public class Employee {
    int id;
    String name;
    double basicSalary;
    double bonusPercentage;
    int teamSize;

    // Default Constructor
    Employee() {
        id = 0;
        name = "Not Assigned";
        basicSalary = 0.0;
        bonusPercentage = 0.0;
        teamSize = 0;
    }

    // Parameterized Constructor
    Employee(int id, String name, double basicSalary,
             double bonusPercentage, int teamSize) {
        this.id = id;
        this.name = name;
        this.basicSalary = basicSalary;
        this.bonusPercentage = bonusPercentage;
        this.teamSize = teamSize;
    }

    // Calculate Total Salary
    double calculateTotalSalary() {
        return basicSalary + (basicSalary * bonusPercentage / 100);
    }

    // Display Details
    void display() {
        System.out.println("Employee ID: " + id);
        System.out.println("Employee Name: " + name);
        System.out.println("Basic Salary: " + basicSalary);
        System.out.println("Bonus Percentage: " + bonusPercentage + "%");
        System.out.println("Team Size: " + teamSize);
        System.out.println("Total Salary: " + calculateTotalSalary());
        System.out.println("--------------------------");
    }

    public static void main(String[] args) {

        Employee m1 = new Employee(101, "Ravi", 30000, 10, 5);

        Employee m2 = new Employee();

        System.out.println("Manager 1 Details:");
        m1.display();

        System.out.println("Manager 2 Details:");
        m2.display();
    }
}
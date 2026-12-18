public class Institution {

    String institutionName;
    String collegeName;
    String departmentName;

    // Constructor
    Institution(String institutionName, String collegeName,
                String departmentName) {

        this.institutionName = institutionName;
        this.collegeName = collegeName;
        this.departmentName = departmentName;

        System.out.println("Institution Created");
        System.out.println("College Created");
        System.out.println("Department Created");
    }

    void display() {
        System.out.println("\nInstitution Details");
        System.out.println("Institution: " + institutionName);
        System.out.println("College: " + collegeName);
        System.out.println("Department: " + departmentName);
    }

    // Cleanup methods
    void cleanup() {
        System.out.println("\nDepartment Destroyed");
        System.out.println("College Destroyed");
        System.out.println("Institution Destroyed");
    }

    public static void main(String[] args) {

        Institution obj = new Institution(
            "ABC Institution",
            "ABC Engineering College",
            "Computer Science"
        );

        obj.display();

        obj.cleanup();
    }
}
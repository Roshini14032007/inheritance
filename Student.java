public class Student {
    String name;
    int age;
    int rollNumber;
    String department;
    double cgpa;
    String thesisTitle;

    // Parameterized Constructor
    Student(String name, int age, int rollNumber,
            String department, double cgpa, String thesisTitle) {

        this.name = name;
        this.age = age;
        this.rollNumber = rollNumber;
        this.department = department;
        this.cgpa = cgpa;
        this.thesisTitle = thesisTitle;
    }

    // Calculate Grade
    String calculateGrade() {
        if (cgpa >= 8.5) {
            return "Distinction";
        } else if (cgpa >= 7.0) {
            return "First Class";
        } else {
            return "Pass";
        }
    }

    // Display Details
    void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Department: " + department);
        System.out.println("CGPA: " + cgpa);
        System.out.println("Thesis Title: " + thesisTitle);
        System.out.println("Result: " + calculateGrade());
        System.out.println("--------------------------");
    }

    public static void main(String[] args) {

        Student s1 = new Student(
            "Ravi", 23, 101, "Computer Science",
            9.2, "Artificial Intelligence"
        );

        Student s2 = new Student(
            "Priya", 24, 102, "Information Technology",
            7.5, "Cloud Computing"
        );

        Student s3 = new Student(
            "Arun", 25, 103, "Electronics",
            6.5, "IoT Technology"
        );

        System.out.println("Student 1 Details:");
        s1.display();

        System.out.println("Student 2 Details:");
        s2.display();

        System.out.println("Student 3 Details:");
        s3.display();
    }
}
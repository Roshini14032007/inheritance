
public class Vehicle {
    int registrationNumber;
    String brand;
    double rentPerDay;
    int seats;
    boolean ac;

    // Default Constructor
    Vehicle() {
        System.out.println("Default Constructor Called");
        registrationNumber = 0;
        brand = "Not Assigned";
        rentPerDay = 0.0;
        seats = 0;
        ac = false;
    }

    // Parameterized Constructor
    Vehicle(int registrationNumber, String brand,
            double rentPerDay, int seats, boolean ac) {
        System.out.println("Parameterized Constructor Called");
        this.registrationNumber = registrationNumber;
        this.brand = brand;
        this.rentPerDay = rentPerDay;
        this.seats = seats;
        this.ac = ac;
    }

    // Copy Constructor
    Vehicle(Vehicle v) {
        System.out.println("Copy Constructor Called");
        this.registrationNumber = v.registrationNumber;
        this.brand = v.brand;
        this.rentPerDay = v.rentPerDay;
        this.seats = v.seats;
        this.ac = v.ac;
    }

    // Calculate Rent
    double calculateRent(int days) {
        double total = rentPerDay * days;

        if (ac) {
            total = total + (total * 10 / 100);
        }

        return total;
    }

    // Display Details
    void display(int days) {
        System.out.println("Registration Number: " + registrationNumber);
        System.out.println("Brand: " + brand);
        System.out.println("Rent Per Day: " + rentPerDay);
        System.out.println("Seats: " + seats);
        System.out.println("AC: " + ac);
        System.out.println("Total Rent for " + days +
                           " days: " + calculateRent(days));
        System.out.println("--------------------------");
    }

    public static void main(String[] args) {

        // Fully specified vehicle
        Vehicle v1 = new Vehicle(101, "Toyota", 2000, 5, true);

        // Placeholder vehicle
        Vehicle v2 = new Vehicle();

        // Clone existing vehicle
        Vehicle v3 = new Vehicle(v1);

        System.out.println("\nVehicle 1 Details:");
        v1.display(3);

        System.out.println("Vehicle 2 Details:");
        v2.display(3);

        System.out.println("Vehicle 3 Details:");
        v3.display(3);
    }
}
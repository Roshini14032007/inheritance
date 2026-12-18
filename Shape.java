import java.util.ArrayList;

public class Shape {

    String name;
    double dimension1;
    double dimension2;

    // Constructor
    Shape(String name, double dimension1, double dimension2) {
        this.name = name;
        this.dimension1 = dimension1;
        this.dimension2 = dimension2;
    }

    // Calculate area
    double calculateArea() {

        if (name.equalsIgnoreCase("Circle")) {
            return 3.14 * dimension1 * dimension1;
        }
        else if (name.equalsIgnoreCase("Rectangle")) {
            return dimension1 * dimension2;
        }
        else if (name.equalsIgnoreCase("Triangle")) {
            return 0.5 * dimension1 * dimension2;
        }

        return 0;
    }

    void display() {
        System.out.println(name + " Area: " + calculateArea());
    }

    public static void main(String[] args) {

        ArrayList<Shape> shapes = new ArrayList<>();

        Shape s1 = new Shape("Circle", 5, 0);
        Shape s2 = new Shape("Rectangle", 4, 6);
        Shape s3 = new Shape("Triangle", 8, 5);

        shapes.add(s1);
        shapes.add(s2);
        shapes.add(s3);

        System.out.println("Shape Details:");

        Shape largest = shapes.get(0);

        for (Shape s : shapes) {
            s.display();

            if (s.calculateArea() > largest.calculateArea()) {
                largest = s;
            }
        }

        System.out.println("--------------------------");
        System.out.println("Largest Shape: " + largest.name);
        System.out.println("Largest Area: " + largest.calculateArea());
    }
}
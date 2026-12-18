public class Smartphone {

    int id;
    String name;
    double price;

    int warrantyMonths;
    String brand;

    int ram;
    int storage;
    int battery;

    // Constructor
    Smartphone(int id, String name, double price,
               int warrantyMonths, String brand,
               int ram, int storage, int battery) {

        this.id = id;
        this.name = name;
        this.price = price;
        this.warrantyMonths = warrantyMonths;
        this.brand = brand;
        this.ram = ram;
        this.storage = storage;
        this.battery = battery;
    }

    // Product level: original price
    double finalPrice() {
        return price;
    }

    // ElectronicProduct level: add 18% GST
    double priceWithGST() {
        return finalPrice() + (finalPrice() * 18 / 100);
    }

    // Smartphone level: apply exchange discount
    double smartphoneFinalPrice() {
        double gstPrice = priceWithGST();
        double exchangeDiscount = 2000;

        return gstPrice - exchangeDiscount;
    }

    void display() {
        System.out.println("Smartphone Details");
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Brand: " + brand);
        System.out.println("Price: " + price);
        System.out.println("Warranty: " + warrantyMonths + " months");
        System.out.println("RAM: " + ram + " GB");
        System.out.println("Storage: " + storage + " GB");
        System.out.println("Battery: " + battery + " mAh");

        System.out.println("--------------------------");
        System.out.println("Original Price: " + finalPrice());
        System.out.println("Price with 18% GST: " + priceWithGST());
        System.out.println("Exchange Discount: 2000.0");
        System.out.println("Final Price: " + smartphoneFinalPrice());
    }

    public static void main(String[] args) {

        Smartphone s1 = new Smartphone(
            101, "Galaxy S24", 50000,
            12, "Samsung", 8, 256, 5000
        );

        s1.display();
    }
}
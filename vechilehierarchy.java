import java.util.Scanner;

interface VehicleOperations {
    void start();
    double calculateMileage();
}

class Vehicle {
    protected String brand;

    public Vehicle(String brand) {
        this.brand = brand;
    }

    public void display() {
        System.out.println("Brand: " + brand);
    }
}

class Car extends Vehicle implements VehicleOperations {
    private int seats;

    public Car(String brand, int seats) {
        super(brand);
        this.seats = seats;
    }

    public void start() {
        System.out.println("Car is starting...");
    }

    public double calculateMileage() {
        return 15.0;
    }

    public void display() {
        super.display();
        System.out.println("Type: Car");
        System.out.println("Seats: " + seats);
        System.out.println("Mileage: " + calculateMileage() + " km/l");
    }
}

class Bike extends Vehicle implements VehicleOperations {
    private boolean hasGear;

    public Bike(String brand, boolean hasGear) {
        super(brand);
        this.hasGear = hasGear;
    }

    public void start() {
        System.out.println("Bike is starting...");
    }

    public double calculateMileage() {
        return 45.0;
    }

    public void display() {
        super.display();
        System.out.println("Type: Bike");
        System.out.println("Has Gear: " + hasGear);
        System.out.println("Mileage: " + calculateMileage() + " km/l");
    }
}

public class VehicleApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("1. Car");
        System.out.println("2. Bike");
        System.out.print("Enter choice: ");
        int choice = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter brand: ");
        String brand = sc.nextLine();

        Vehicle v;

        if (choice == 1) {
            System.out.print("Enter number of seats: ");
            int seats = sc.nextInt();
            v = new Car(brand, seats);
        } else {
            System.out.print("Has gear (true/false): ");
            boolean gear = sc.nextBoolean();
            v = new Bike(brand, gear);
        }

        System.out.println("\n--- Vehicle Details ---");
        v.display();

        ((VehicleOperations) v).start();

        sc.close();
    }
}
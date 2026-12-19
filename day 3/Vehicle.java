
class Vehicle {

    String brand;
    int speed;

    // Parent constructor
    Vehicle(String brand, int speed) {
        this.brand = brand;
        this.speed = speed;
    }

    void start() {
        System.out.println(brand + " is starting...");
    }

    void displayInfo() {
        System.out.println("Brand: " + brand);
        System.out.println("Speed: " + speed);
    }
}

// Child class Car
class Car extends Vehicle {

    int doors;

    Car(String brand, int speed, int doors) {
        super(brand, speed);
        this.doors = doors;
    }

    void displayInfo() {
        super.displayInfo();
        System.out.println("Number of Doors: " + doors);
    }
}

// Child class Bike
class Bike extends Vehicle {

    int gear;

    Bike(String brand, int speed, int gear) {
        super(brand, speed);
        this.gear = gear;
    }

    void displayInfo() {
        super.displayInfo();
        System.out.println("Number of Gears: " + gear);
    }
}

// Main class
class Main {

    public static void main(String[] args) {

        Car c1 = new Car("BMW", 180, 4);

        Bike b1 = new Bike("Yamaha", 120, 5);

        System.out.println("CAR DETAILS");
        c1.start();
        c1.displayInfo();

        System.out.println("\nBIKE DETAILS");
        b1.start();
        b1.displayInfo();
    }
}


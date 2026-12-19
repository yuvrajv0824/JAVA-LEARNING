package com.javaclean.WEEKEND_TESTS;


public class INHERT_WORKOUTS {

    public static void main(String[] args) {

        // 1. Single Inheritance: Vehicles -> cars
        System.out.println("=== SINGLE INHERITANCE ===");
        cars c = new cars("Honda", 120, 4);
        c.displayVehicle();
        c.displayCar();

        // 2. Hierarchical Inheritance: Vehicles -> Bike (shares Vehicles with cars)
        System.out.println("\n=== HIERARCHICAL INHERITANCE (Bike) ===");
        Bike b = new Bike("Yamaha", 95, true);
        b.displayVehicle();
        b.displayBike();

        // 3. Multilevel + Hybrid Inheritance: Vehicles -> cars -> ElectricCar
        System.out.println("\n=== MULTILEVEL / HYBRID INHERITANCE (ElectricCar) ===");
        ElectricCar ev = new ElectricCar("Tesla", 200, 4, 75);
        ev.displayVehicle();
        ev.displayCar();
        ev.displayElectricCar();

    }
}


// 1A - Parent class
class Vehicles {

    String brand;
    int speed;

    // Parent class constructor
    Vehicles(String brand, int speed) {
        this.brand = brand;
        this.speed = speed;
    }

    void displayVehicle() {
        System.out.println("Brand: " + brand);
        System.out.println("Speed: " + speed);
    }
}


// Child class
class cars extends Vehicles {

    int doors;

    // Child class constructor
    cars(String brand, int speed, int doors) {

        super(brand, speed);

        this.doors = doors;
    }

    void displayCar() {
        System.out.println("Doors: " + doors);
    }
}


// Hierarchical Inheritance: Vehicles -> Bike
class Bike extends Vehicles {

    boolean hasGear;

    Bike(String brand, int speed, boolean hasGear) {
        super(brand, speed);
        this.hasGear = hasGear;
    }

    void displayBike() {
        System.out.println("Has Gear: " + hasGear);
    }
}


// Multilevel Inheritance: Vehicles -> cars -> ElectricCar
// Combined with Bike above, this whole tree forms Hybrid Inheritance!
class ElectricCar extends cars {

    int batteryKWh;

    ElectricCar(String brand, int speed, int doors, int batteryKWh) {
        super(brand, speed, doors);
        this.batteryKWh = batteryKWh;
    }

    void displayElectricCar() {
        System.out.println("Battery: " + batteryKWh + " kWh");
    }
}

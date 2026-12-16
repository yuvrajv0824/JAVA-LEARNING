package com.javaclean.WEEKEND_TESTS;


public class INHERT_WORKOUTS {

    public static void main(String[] args) {

        // 1B - Object creation
        cars c = new cars("Honda", 120, 4);

        // Calling parent and child methods
        c.displayVehicle();
        c.displayCar();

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

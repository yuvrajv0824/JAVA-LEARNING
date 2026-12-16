package com.javaclean.OOPS;

/*
    INHERITANCE

    Inheritance is an OOP concept where one class acquires
    the accessible fields and methods of another class.

    Parent class = Superclass
    Child class  = Subclass

    extends = keyword used to inherit a class.

    IS-A relationship:
    Car IS-A Vehicle.
    Bike IS-A Vehicle.

    The child class can use inherited fields and methods
    without declaring them again.


    TYPES OF INHERITANCE

    1. SINGLE INHERITANCE

       One parent class and one child class.

       Vehicle
          |
         Car

    2. MULTILEVEL INHERITANCE

       A class inherits from another child class,
       creating an inheritance chain.

       Vehicle
          |
         Car
          |
       SportsCar

    3. HIERARCHICAL INHERITANCE

       Multiple child classes inherit from one parent.

              Vehicle
              /     \
            Car     Bike

    4. MULTIPLE INHERITANCE

       One child class inherits from multiple parent classes.

       Parent1     Parent2
           \       /
            Child

       Java does not support multiple inheritance
       through classes.

    5. HYBRID INHERITANCE

       Combination of two or more inheritance types.

       Here, hierarchical + multilevel inheritance.

                    Vehicle
                   /       \
                 Car       Bike
                /   \
          SportsCar  ElectricCar


    IMPORTANT POINTS

    1. Java uses extends for class inheritance.
    2. A class can directly extend only one class.
    3. Accessible fields and methods can be inherited.
    4. Constructors are not inherited.
    5. Private members cannot be accessed directly
       from the child class.
    6. Each object has its own instance field values.
*/


public class INHERT {

    public static void main(String[] args) {

        // SINGLE INHERITANCE
        System.out.println("\nSINGLE INHERITANCE");

        Car car = new Car();

        car.speed = 120;
        car.wheels = 4;
        car.doors = 2;

        car.displayVehicle();
        car.displayCar();


        // MULTILEVEL INHERITANCE
        System.out.println("\nMULTILEVEL INHERITANCE");

        SportsCar sportsCar = new SportsCar();

        sportsCar.speed = 200;
        sportsCar.wheels = 4;
        sportsCar.doors = 2;
        sportsCar.turbo = true;

        sportsCar.displayVehicle();
        sportsCar.displayCar();
        sportsCar.displaySportsCar();


        // HIERARCHICAL INHERITANCE
        System.out.println("\nHIERARCHICAL INHERITANCE");

        Car familyCar = new Car();

        familyCar.speed = 100;
        familyCar.wheels = 4;
        familyCar.doors = 4;

        Bike bike = new Bike();

        bike.speed = 80;
        bike.wheels = 2;
        bike.seats = 2;

        familyCar.displayVehicle();
        familyCar.displayCar();

        bike.displayVehicle();
        bike.displayBike();


        // HYBRID INHERITANCE
        System.out.println("\nHYBRID INHERITANCE");

        // Hierarchical: Vehicle -> Car, Bike
        // Multilevel: Vehicle -> Car -> SportsCar
        // Multilevel: Vehicle -> Car -> ElectricCar

        SportsCar hybridSportsCar = new SportsCar();

        hybridSportsCar.speed = 220;
        hybridSportsCar.wheels = 4;
        hybridSportsCar.doors = 2;
        hybridSportsCar.turbo = true;

        hybridSportsCar.displayVehicle();
        hybridSportsCar.displayCar();
        hybridSportsCar.displaySportsCar();

        ElectricCar electricCar = new ElectricCar();

        electricCar.speed = 150;
        electricCar.wheels = 4;
        electricCar.doors = 4;
        electricCar.batteryCapacity = 75;

        electricCar.displayVehicle();
        electricCar.displayCar();
        electricCar.displayElectricCar();

        Bike hybridBike = new Bike();

        hybridBike.speed = 80;
        hybridBike.wheels = 2;
        hybridBike.seats = 2;

        hybridBike.displayVehicle();
        hybridBike.displayBike();

    }
}


// PARENT CLASS
// Vehicle is the common parent class.
// Car and Bike inherit its accessible fields and methods.

class Vehicle {

    double speed;

    void go() {
        System.out.println("Vehicle started");
    }

    void stop() {
        System.out.println("Vehicle stopped");
    }

    void displayVehicle() {
        System.out.println("Speed: " + speed);
    }
}


// SINGLE INHERITANCE
// Vehicle -> Car
// Car directly inherits from one parent: Vehicle.
// Car is also used in hierarchical, multilevel
// and hybrid inheritance.

class Car extends Vehicle {

    int wheels;
    int doors;

    void displayCar() {
        System.out.println("Wheels: " + wheels);
        System.out.println("Doors: " + doors);
    }
}


// HIERARCHICAL INHERITANCE
// Vehicle -> Car
// Vehicle -> Bike
// Both Car and Bike inherit from the same parent.

class Bike extends Vehicle {

    int wheels;
    int seats;

    void displayBike() {
        System.out.println("Wheels: " + wheels);
        System.out.println("Seats: " + seats);
    }
}


// MULTILEVEL INHERITANCE
// Vehicle -> Car -> SportsCar
// SportsCar inherits from Car and indirectly from Vehicle.

class SportsCar extends Car {

    boolean turbo;

    void displaySportsCar() {
        System.out.println("Turbo: " + turbo);
    }
}


// MULTILEVEL INHERITANCE
// Vehicle -> Car -> ElectricCar
// ElectricCar also inherits from Car and Vehicle.

class ElectricCar extends Car {

    int batteryCapacity;

    void displayElectricCar() {
        System.out.println("Battery: " + batteryCapacity + " kWh");
    }
}


/*
    MULTIPLE INHERITANCE IN JAVA

    Multiple inheritance means one child class
    inherits from more than one parent class.

    Java does not support multiple inheritance
    through classes.

    Reason:
    It can create ambiguity when two parent classes
    contain the same method.

    This is commonly called the Diamond Problem.

    Java provides interfaces to achieve multiple
    inheritance of type.

    A class can:
    1. Extend one class using extends.
    2. Implement multiple interfaces using implements.

    Example structure:

       Interface1     Interface2
             \         /
                Class

    We will study interfaces and their implementation
    separately.
*/
//started notes more so and droppping code due to exams ok
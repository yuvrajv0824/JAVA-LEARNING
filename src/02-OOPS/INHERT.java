
public class INHERT {

    public static void main(String[] args) {

        // Inheritance = one class acquiring
        // attributes and methods of another class.
// INHERITANCE
// Inheritance = process where one class acquires
// attributes (fields) and methods of another class.

// Parent class = Superclass
// Child class = Subclass
// extends = keyword used to inherit a class.

// IS-A relationship:
// Car IS-A Vehicle
// Bike IS-A Vehicle

// Parent class members can be reused by child classes.

// Types of inheritance in Java:
// 1. Single
// 2. Multilevel
// 3. Hierarchical
// 4. Multiple (through interfaces)
// 5. Hybrid (through interfaces)
        Car cars = new Car();
        cars.go();
        cars.stop();

        Bike bikes = new Bike();
        bikes.go();
        bikes.stop();

        System.out.println(cars.speed);
        System.out.println(bikes.speed);
        System.out.println(cars.door);
    }
}

// Parent / Superclass
class Vehicle {

    double speed;

    void go() {
        System.out.println("started");
    }

    void stop() {
        System.out.println("stopped");
    }
}

// Child / Subclass
class Car extends Vehicle {

    int wheels = 4;
    int door = 2;
}

// Child / Subclass
class Bike extends Vehicle {

    int wheels = 2;
    int seat = 2;
}

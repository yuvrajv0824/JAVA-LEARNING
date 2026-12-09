
public class INHERT {
    /*  TYPES OF INHERITANCE

    1. SINGLE INHERITANCE
       One child inherits from one parent.

           A
           |
           B

       Example: Car extends Vehicle
       Java: Supported.

    2. MULTILEVEL INHERITANCE
       Inheritance forms a chain of classes.

           A
           |
           B
           |
           C

       Example: Animal -> Dog -> Puppy
       Java: Supported.
       C can access accessible inherited members
       from A and B.

    3. HIERARCHICAL INHERITANCE
       Multiple children inherit from one parent.

             A
            / \
           B   C

       Example: Vehicle -> Car, Bike
       Java: Supported.

    4. MULTIPLE INHERITANCE
       One child inherits from multiple parents.

           A   B
            \ /
             C

       Java: Not supported through classes.
       Reason: Can cause method ambiguity
       (Diamond Problem).
       Alternative: Implement multiple interfaces.

    5. HYBRID INHERITANCE
       Combination of two or more inheritance types.

             A
            / \
           B   C
            \ /
             D

       Java: Not supported through classes alone.
       Can be achieved using classes and interfaces.

    INTERVIEW POINTS
    1. Which inheritance types does Java support
       through classes?
       Single, Multilevel and Hierarchical.

    2. Why doesn't Java support multiple
       inheritance through classes?
       To avoid ambiguity and complexity.

    3. What is the Diamond Problem?
       Ambiguity caused by conflicting inherited
       method implementations.

    4. How does Java support multiple inheritance?
       Through interfaces.
    */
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


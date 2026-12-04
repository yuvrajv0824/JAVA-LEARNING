import org.w3c.dom.ls.LSOutput;

/*
OOP - OBJECT-ORIENTED PROGRAMMING

WHAT IS OOP?
OOP stands for Object-Oriented Programming.
It is a programming approach where we organize code
using classes and objects.

WHY DO WE USE OOP?
1. Code reusability.
2. Better code organization.
3. Data protection.
4. Easier maintenance.
5. Makes large applications easier to manage.

HOW DOES OOP WORK?
1. Create a class (blueprint).
2. Create objects using that class.
3. Objects contain their own data and use methods.
4. Organize and reuse code using OOP principles.


FOUR PILLARS OF OOP

1. ENCAPSULATION
WHAT: Wrapping data and methods into a single unit.
WHY: Protects data from direct, uncontrolled access.
HOW: Use private variables, getters and setters.

2. INHERITANCE
WHAT: One class acquires properties and methods from another.
WHY: Reuses existing code and reduces duplication.
HOW: Using the extends keyword.

3. POLYMORPHISM
WHAT: One name, multiple behaviours.
WHY: Allows the same method call to perform different actions.
HOW:
- Overloading: Same method name, different parameters.
  (Compile-time polymorphism)
- Overriding: Child class provides its own implementation
  of an inherited method.
  (Runtime polymorphism)

4. ABSTRACTION
WHAT: Hiding implementation details and exposing essentials.
WHY: Reduces complexity and hides unnecessary details.
HOW: Using abstract classes and interfaces.


BASIC OOP TERMINOLOGY

1. CLASS: Blueprint used to create objects.
2. OBJECT: An instance of a class.
3. VARIABLE: Stores data or information.
4. METHOD: A block of code that performs an action.
5. CONSTRUCTOR: Initializes an object. Has the same name
   as its class and has no return type.
6. INSTANCE VARIABLE: Declared inside a class but outside
   methods. Each object gets its own copy.
7. REFERENCE VARIABLE: Stores a reference to an object.


ENUM

WHAT:
Enum stands for Enumeration. It is a special Java type
used to define a fixed collection of named constants.

WHY:
- Restricts variables to predefined values.
- Prevents invalid or unexpected values.
- Provides type safety.
- Makes code easier to understand.

HOW:
- Declared using the enum keyword.
- Constants are defined inside curly braces.
- Accessed using EnumName.CONSTANT.
- Can be used as a variable data type.

WHY NOT STRING?
String can store any text, including invalid values.
Enum only accepts constants declared inside it.

USEFUL ENUM METHODS:
1. values() - Returns an array of all enum constants.
2. valueOf() - Converts a matching String into an enum constant.
3. ordinal() - Returns the position, starting from 0.
4. name() - Returns the exact declared constant name.

IMPORTANT:
- Enum constants are implicitly public, static and final.
- Enum cannot be instantiated using the new keyword.
- Enum can also contain constructors, variables and methods.
- Avoid ordinal() for permanent IDs because reordering
  constants changes their positions.
*/
public class OOPS_BASICS {

    public static void main(String[] args) {

        // OBJECT CREATION:
        // Emp is the class, e1 and e2 are reference variables.
        // new creates objects and calls their constructors.

        empp e1 = new empp();
        empp e2 = new empp();


        // INSTANCE VARIABLES:
        // Each object has its own copy of these variables.

        e1.name = "Yuvraj";
        e1.age = 22;
        e1.department = Department.MCA;

        e2.name = "muffin";
        e2.age = 03;
        e2.department = Department.BCA;


        // METHOD CALL:
        // Calling the display() method using objects.

        e1.display();
        e2.display();


        // ENUM - values():
        // Returns all constants declared inside Department.

        for (Department d : Department.values()) {
            System.out.println(d);
        }


        // ENUM - valueOf():
        // Converts a matching String into an enum constant.

        Department d = Department.valueOf("MCA");
        System.out.println("Selected: " + d);


        // ENUM - name():
        // Returns the exact name of the enum constant.

        System.out.println("Name: " + d.name());


        // ENUM - ordinal():
        // Returns the position of the constant, starting from 0.

        System.out.println("Position: " + d.ordinal());
    }
}


// HELPER CLASS:
// A class declared outside the main class.
// It contains the employee's data and behaviour.

class empp {

    // INSTANCE VARIABLES:
    // Each Emp object has its own name, age and department.

    String name;
    int age;
    Department department;


    // CONSTRUCTOR:
    // Executes automatically when an Emp object is created.
    // Has the same name as the class and no return type.

    empp() {
        System.out.println("Employee object created");
    }


    // INSTANCE METHOD:
    // Defines the behaviour of an Emp object.
    // Displays the details of the current object.

    void display() {

        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Department: " + department);

    }
}


// ENUM DECLARATION:
// Department is a custom data type with fixed constants.
// Only MCA, BCA, MBA and BCOM are valid Department values.

enum Department {
    MCA,
    BCA,
    MBA,
    BCOM
}


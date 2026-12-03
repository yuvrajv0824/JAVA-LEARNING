public class STATIC_FINAL {

    /*
    STATIC NOTES:

    1. static belongs to the class, not individual objects.

    2. Static variables:
       - Shared among all objects.
       - Can be accessed using the class name.
       - Can be modified if access permissions allow it.

    3. Static methods:
       - Can directly access static members.
       - Cannot directly access non-static members.
       - Can access non-static members through an object.
       - Cannot use this or super directly.

    4. Non-static methods:
       - Can directly access both static and non-static members.

    5. Access modifiers control accessibility.

    6. Static initialization block:
       - Executes once when the class is initialized.

    IMPORTANT:
    - Static variable -> Class name.
    - Non-static variable -> Object.
    - Static method -> Class name.
    - Non-static method -> Object.


    FINAL NOTES:

    1. final variable -> Cannot be reassigned.
    2. final method -> Cannot be overridden.
    3. final class -> Cannot be inherited.


    THIS NOTES:

    1. this refers to the current object.
    2. Used to distinguish instance variables from parameters.
    3. Cannot be used directly inside a static method.
    */

    public static void main(String[] args) {

        // Creating objects
        Emp e1 = new Emp();
        Emp e2 = new Emp();

        // Using this through setName()
        e1.setName("Yuvraj");
        e2.setName("Aria");

        // Modifying shared static variable
        Emp.company = "ABC Company";

        // Displaying individual object values
        System.out.println("Employee 1: " + e1.name);
        System.out.println("Employee 2: " + e2.name);

        // Accessing shared static variable
        System.out.println("Company: " + Emp.company);

        // Accessing static method
        Emp.displayCompany();

        // Accessing final variable
        System.out.println("Employee ID: " + e1.empID);

        // e1.empID = 200; // Error: Cannot reassign final variable

        // Accessing static nested class
        Emp.key k = new Emp.key();

        // Calling final method inside nested class
        k.display();
    }
}


// Separate helper class
class Emp {

    // Static variable: Shared among all objects
    static String company = "PES Company";

    // Instance variable: Individual object value
    String name;

    // Final variable: Cannot be reassigned
    final int empID = 101;


    // Constructor
    Emp() {
        System.out.println("Employee object created");
    }


    // Using this keyword
    void setName(String name) {

        // this.name = instance variable
        // name = method parameter
        this.name = name;
    }


    // Static method
    static void displayCompany() {
        System.out.println("Welcome to " + company);
    }


    /*
    FINAL KEYWORD:

    final variable -> Cannot be reassigned.
    final method -> Cannot be overridden.
    final class -> Cannot be inherited.
    */


    // Static final nested class
    static final class key {

        final float marks = 89.0f;

        final void display() {
            System.out.println("Final marks: " + marks);
        }
    }
}

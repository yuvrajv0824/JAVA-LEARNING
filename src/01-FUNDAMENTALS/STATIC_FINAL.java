public class STATIC_FINAL {
/*
specifically for static:
- Can be accessed outside the class.
- Can be modified outside the class.
- Can be accessed inside the class.
- Shared among all objects of that class.

ok static to non-static access is no ,but non to static is yes

static allows you to access shared information directly through the class, without creating an object.
The simple rule: IMP
- Calling a static method → use the class name.
- Calling a non-static method → use an object
 */
    public static void main(String[] args) {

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

5. Access modifiers still control accessibility.

6. Static initialization block:
   - Executes once when the class is initialized.

IMPORTANT:
- Static variable -> Class name.
- Non-static variable -> Object.
- Static method -> Class name.
- Non-static method -> Object.
*/

        // static -> Belongs to the class
        // private -> Accessible only inside its declaring class

        Emp e1 = new Emp();
        Emp e2 = new Emp();

        // Assigning individual object values
        e1.name = "Yuvraj";
        e2.name = "Aria";

        // Modifying shared static variable
        Emp.company = "ABC Company";

        // Displaying individual object values
        System.out.println("Employee 1: " + e1.name);
        System.out.println("Employee 2: " + e2.name);

        // Both objects share the same static variable
        System.out.println("Company: " + Emp.company);

        // Accessing static method
        Emp.displayCompany();

        // Accessing final variable
        System.out.println("Employee ID: " + e1.empID);

        // e1.empID = 200; // Error: Cannot reassign final variable

    }
}

// Separate class in the same file
class Emp {

    // Static variable: Shared by all objects
    static String company = "PES Company";

    // Instance variable: Individual object value
    String name;

    // Final variable: Cannot be reassigned
    final int empID = 101;

    // Static method: Belongs to the class
    static void displayCompany() {
        System.out.println("Welcome to " + company);
    }

}

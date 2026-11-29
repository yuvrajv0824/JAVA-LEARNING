public class CONTRUCTOR_DESTRUCTOR {
    /* in short A constructor is a special initializer of a class, written with method-like syntax.
CONSTRUCTOR (What / Why / How):

so yuvraj is args and stud_name is parameter?

WHAT:
A constructor is a special class member that automatically runs
when an object is created using new.

WHY:
It initializes an object's instance variables at creation time,
so the object starts with required values.

HOW:
- Constructor name must exactly match the class name.
- It has no return type, not even void.
- It runs automatically; we do not call it like a normal method.
- It can receive parameters to initialize object data.

SYNTAX:
ClassName(parameters) {
   // initialization
}

EXAMPLE FLOW:
Student stud1 = new Student("Aarav", 20);

new Student(...) → creates the object and runs Student constructor.
stud1            → reference variable pointing to that object.

INTERVIEW:
A constructor is a special member of a class used to initialize
objects. It has the same name as the class, no return type, and
runs automatically during object creation.
*/
    public static void main(String[] args) {
        Student stud = new Student();
        stud.age = 10;// wasted due to  assign as parameter rather a var
        stud.name = "yuvraj";

        /*
Student class       → blueprint class
Student()           → constructor
new Student()       → creates obj ,runs constructor
         */

        System.out.println("After assignment - age: " + stud.age + " name: " + stud.name);

        /*
CONSTRUCTOR TYPES:

1. Default Constructor:
- Java automatically provides it only when we write no constructor at all.
- It has no parameters.

2. No-Argument Constructor:
- Written by us.
- Has no parameters.
- Can set our own default values.

3. Parameterized Constructor:
- Written by us.
- Has parameters to receive values during object creation.
*/

        // 1 DEFAULT CONSTRUCTOR:
        // Java provides DefaultStudent() automatically because no constructor is written.
        DefaultStudent stud1 = new DefaultStudent();
        System.out.println("Default name: " + stud1.name); // null
        System.out.println("Default age: " + stud1.age);   // 0

        // 2 NO-ARGUMENT CONSTRUCTOR:
        // We wrote NoArgumentStudent() ourselves.
        NoArgumentStudent stud2 = new NoArgumentStudent();
        System.out.println("No-arg name: " + stud2.name); // Not assigned
        System.out.println("No-arg age: " + stud2.age);   // 0

        // 3 PARAMETERIZED CONSTRUCTOR:
        // Values are passed while creating the object.
        ParameterizedStudent stud3 = new ParameterizedStudent("Aria", 03);
        System.out.println("Parameterized name: " + stud3.name);
        System.out.println("Parameterized age: " + stud3.age);
    }
    static class Student {

        String name;
        int age;
        // Constructor:
        // Same name as class, no return type, runs when new Student() is used.
        Student()
        {
            name = "Not assigned";
            //giving an object valid starting data. Eg:default entry for null info of stud in DB
            age = 0;
            System.out.println("Student object created.");
            System.out.println("age:" + age + " " + "name:" + name);
        }
    }
} // Default constructor: Java creates it automatically because we wrote no constructor.
class DefaultStudent {
    String name;
    int age;
} // No-argument constructor: written by us and receives no parameters.
class NoArgumentStudent {
    String name;
    int age;

    NoArgumentStudent() {
        name = "Not assigned";
        age = 0;
    }
} // Parameterized constructor: written by us and receives values during object creation.
class ParameterizedStudent {
    String name;
    int age;

    ParameterizedStudent(String studentName, int studentAge) {
        name = studentName;
        age = studentAge;
    }
}
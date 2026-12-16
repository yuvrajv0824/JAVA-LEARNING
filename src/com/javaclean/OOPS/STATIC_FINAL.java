package com.javaclean.OOPS;

// Static decides ownership; access modifiers decide permission. IMP rule
public class STATIC_FINAL {
//static method use the class.method.var to access so
    /*
    Static is the shared garden of the house; non-static is each person's private room.
    Ownership tells us where it belongs, while access modifiers decide who can enter.

    STATIC NOTES:

    1. static = modifier. A single copy of a static variable
       is created and shared, where the class owns the static member.

       It gives a member class-level ownership rather than individual object ownership.
       - Static variable -> belongs to the class.
       - Static method -> belongs to the class.
       - Static nested class -> belongs to the outer class, rather than an instance of it.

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
    Usage	What it locks
final variable	Reassignment
final method	Overriding (inheritance behaviour)
final class	    Inheritance

    1. this refers to the current object.
    2. Used to distinguish instance variables from parameters.
    3. Cannot be used directly inside a static method.
    */
    public static void main(String[] args) {
  final String animal="cat";
 /*
 // pet="dog"; locked error so
final variable
Once assigned, you cannot reassign it.

final class
Nobody can inherit from that class.
final method

A child class cannot override that method.
  */
        System.out.println("pet:"+animal);
        // Creating an object of the outer class.
        STATIC_FINAL outer = new STATIC_FINAL();

        // Creating two friend objects using the outer object.
        frd frd1 = outer.new frd("Aria");
        frd frd2 = outer.new frd("Muffin");

        // Accessing static variable using inner class name.
        System.out.println("Total Friends: " + frd.no_of_frd);

        // Accessing individual instance variables.
        System.out.println("Friend 1: " + frd1.name);
        System.out.println("Friend 2: " + frd2.name);

        // Accessing static method using inner class name.
        frd.display();
        // Creating pet objects without an outer object.
        pet pet1 = new pet(3.6);
        pet pet2 = new pet(3.5);

        // Accessing individual instance variables through objects.
        pet1.display();
        pet2.display();
        pet.display_count();
    }
    // NON-STATIC INNER CLASS:
    // Requires an object of STATIC_FINAL to create its objects.
    // Can contain static members in Java 16 and later.

    public class frd {

        // Instance variable:
        // Each friend object has its own name.
        String name;

        // Static variable:
        // One shared counter for all friend objects.
        static int no_of_frd = 0;

        // CONSTRUCTOR:
        // Executes whenever a new friend object is created.
        frd(String name) {

            // this.name refers to the current object's variable.
            // name refers to the constructor parameter.
            this.name = name;

            // Increases the shared counter by one.
            no_of_frd++;
        }
//final method checking
        final static void display() {
            System.out.println("You have this many friends: " + no_of_frd);
        }
    }// STATIC NESTED CLASS:
    // Does not require an object of STATIC_FINAL to create its objects.

    public static class pet {

        // Instance variable:
        // Each pet object has its own age.
        double pet_age;

        // Static variable:
        // Shared counter for all pet objects.
        static int pet_count = 0;


        // CONSTRUCTOR:
        pet(double pet_age) {
            this.pet_age = pet_age;  //guide to curent obj so default value are not given so
            //Without this, when both names are identical,
            // Java treats both references as the constructor parameter, so the object's variable remains 0.
            pet_count++;
        }

        // Non-static method:
        // Displays the individual pet's age.
        void display() {
            System.out.println("Pet Age: " + this.pet_age);
        }
        static void display_count()
        {
            System.out.println("pet count:"+pet_count);
        }
    }
}

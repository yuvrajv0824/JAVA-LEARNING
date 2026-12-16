package com.javaclean.OOPS;

public class CONTRUCTOR_DESTRUCTOR {
    /* in short A constructor is a special initializer of a class, written with method-like syntax.
CONSTRUCTOR (What / Why / How):

so yuvraj is args and stud_name is parameter?

Student(String name, int age)  {  // Student = class name and constructor name
    this.name = name;            // this.name = instance variable, name = parameter
    this.age = age;             // this.age = instance variable, age = parameter
}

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
        ParameterizedStudent stud3 = new ParameterizedStudent("Aria", 3);
        System.out.println("Parameterized name: " + stud3.name);
        System.out.println("Parameterized age: " + stud3.age);

        /*
THIS KEYWORD:
this refers to the current object.
this.name means instance variable name of the current object.
name means constructor parameter.
*/
        //so this is acts like bro store this value in this var,guide path
        ThisStudent stud4 = new ThisStudent("Yuvraj", 22);
        stud4.display();

        /*
STATIC VS NON-STATIC:
Static member belongs to class and is called using ClassName.
Non-static member belongs to object and is called using object name.
*/
        StaticStudent.showCollege();
        StaticStudent stud5 = new StaticStudent("muffin");
        stud5.introduce();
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
}

// Default constructor: Java creates it automatically because we wrote no constructor.
class DefaultStudent {
    String name;
    int age;
}

// No-argument constructor: written by us and receives no parameters.
class NoArgumentStudent {
    String name;
    int age;

    NoArgumentStudent() {
        name = "Not assigned";
        age = 0;
    }
}

// Parameterized constructor: written by us and receives values during object creation.
class ParameterizedStudent {
    String name;
    int age;

    ParameterizedStudent(String studentName, int studentAge) {
        name = studentName;
        age = studentAge;
    }
}

// this refers to the current object being created.
class ThisStudent {
    String name;
    int age;

    ThisStudent(String name, int age) {
        this.name = name;
        this.age = age;
    }

    void display() {
        System.out.println("This keyword - Name: " + name + ", Age: " + age);
    }
}

// Static belongs to class; non-static belongs to each object.
class StaticStudent {
    static String college = "ABC College";
    String name;

    StaticStudent(String name) {
        this.name = name;
    }

    static void showCollege() {
        System.out.println("College: " + college);
    }

    void introduce() {
        System.out.println("Student name: " + name);
    }
}

/*
DESTRUCTOR IN JAVA:

Java has no destructor like C++.

C++ uses a destructor to clean an object when it is destroyed.
Java uses Garbage Collection (GC) automatically.

When an object is no longer reachable through any reference,
the Garbage Collector can remove it from memory.

Important:
- We cannot control the exact time when GC removes an object.
- Java has no destructor syntax such as ~ClassName().
- finalize() is old/deprecated and should not be used.
- Resources such as files or database connections are closed using close(),
  which is learned later.
*/

// imp topic for backend

/*
GARBAGE COLLECTION EXAMPLE:

Student temp = new Student();
temp = null;

After temp = null, no reference points to that Student object.
The object becomes eligible for Garbage Collection.

System.gc(); requests Garbage Collection,
but Java does not guarantee when GC will run.
*/
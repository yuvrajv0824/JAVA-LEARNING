package com.javaclean.WEEKEND_TESTS;

public class CONTRUCTOR_WORKOUT {

    /*
    CONSTRUCTOR WORKOUT — A + B

    WORKOUT A:
    1. Create a Book class.
    2. Add instance variables: title and pages.
    3. Create a no-argument constructor.
    4. Set default title as "Not assigned" and pages as 0.
    5. Create two Book objects and call display() for both.

    WORKOUT B:
    1. Create a Student class.
    2. Add instance variables: name and age.
    3. Add static variable: school = "ABC School".
    4. Create a parameterized constructor using this keyword.
    5. Create two Student objects with different name and age values.
    6. Create non-static display() method.
    7. Create static showSchool() method.
    8. Call display() using each object.
    9. Call showSchool() using Student class name.
    */

    public static void main(String[] args) {

        // WORKOUT A ANSWER
        Book book1 = new Book();
        book1.display();

        Book book2 = new Book();
        book2.display();


        // WORKOUT B ANSWER
        Student stud1 = new Student("Aria", 20);
        Student stud2 = new Student("Yuvraj", 22);

        stud1.display();
        stud2.display();

        Student.showSchool();
    }

    // WORKOUT A ANSWER
    static class Book {

        String title;
        int pages;

        // No-argument constructor: gives fixed starting values.
        Book() {
            title = "Not assigned";
            pages = 0;
        }

        void display() {
            System.out.println("Title: " + title + ", Pages: " + pages);
        }
    }

    // WORKOUT B ANSWER
    static class Student {

        String name;
        int age;

        // Static variable: shared by every Student object.
        static String school = "ABC School";

        // Parameterized constructor: receives values while object is created.
        Student(String name, int age) {
            this.name = name;
            this.age = age;
        }

        // Non-static method: uses one object's separate data.
        void display() {
            System.out.println("Name: " + name + ", Age: " + age);
        }

        // Static method: uses shared class data.
        static void showSchool() {
            System.out.println("School: " + school);
        }
    }
}
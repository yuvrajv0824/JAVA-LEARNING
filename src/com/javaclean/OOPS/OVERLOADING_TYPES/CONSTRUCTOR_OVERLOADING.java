
// Custom package under one topic
package com.javaclean.OOPS.OVERLOADING_TYPES;

public class CONSTRUCTOR_OVERLOADING {

    public static void main(String[] args) {
System.out.println("constructor overloading");
        Cons m1 = new Cons();
        Cons m2 = new Cons(10, 20);
        Cons m3 = new Cons(10, 20, 30);

    }
}

// Separate class in the same file
class Cons {

    // Constructor name should be the same as the class name

    Cons() {
        int marks = 10;
        System.out.println("Marks: " + marks);
    }

    Cons(int subj1, int subj2) {
        int marks = subj1 + subj2;
        System.out.println("Marks: " + marks);
    }

    Cons(int subj1, int subj2, int subj3) {
        int marks = subj1 + subj2 + subj3;
        System.out.println("Marks: " + marks);
    }
}

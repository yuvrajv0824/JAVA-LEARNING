package com.javaclean.OOPS.OVERLOADING_TYPES;
public class METHOD_OVERLOADING {

        public static void main(String[] args) {

            Mthd m1 = new Mthd();

            m1.marks();
            m1.marks(10, 20);
            m1.marks(10, 20, 30);

        }
    }

    // Separate class in the same file
    class Mthd {

        // Same method name with different parameters

        void marks() {
            int marks = 10;
            System.out.println("Marks: " + marks);
        }

        void marks(int subj1, int subj2) {
            int marks = subj1 + subj2;
            System.out.println("Marks: " + marks);
        }

        void marks(int subj1, int subj2, int subj3) {
            int marks = subj1 + subj2 + subj3;
            System.out.println("Marks: " + marks);
        }
    }

package com.javaclean.THEORY;

import com.javaclean.OOPS.OVERLOADING_TYPES.METHOD_OVERLOADING;

public class CUSTOM_PACKAGE {

    /*
       JAVA PACKAGES & CUSTOM PACKAGES

    1. WHAT IS A PACKAGE?
       What:
       A namespace (and matching folder under src/) that groups related classes and interfaces.

       Syntax:
       package packageName;          // single package
       package parent.child;         // subpackage (nested folder)

       Rules:
       - Must be the VERY FIRST statement in the .java file (before import & class).
       - Folder path under src/ must match the package name.
       - Valid Java identifier only (no spaces, no '-', cannot start with a digit).

    2. WHAT IT DOES / WHY WE USE IT
       - Avoids class name clashes (e.g. Car in two different packages = no conflict).
       - Organises large projects cleanly by topic or feature.
       - Controls access using default (package-private) and protected modifiers.
       - Makes classes reusable across the project via import.

    3. HOW TO MAKE A CUSTOM PACKAGE
       Step 1: Create a folder under src/ matching the package name
               (e.g. src/com/javaclean/UTILS/Helper.java).
       Step 2: Put `package com.javaclean.UTILS;` as line 1 of the file.
       Step 3: Mark the class & methods `public` so other packages can access them.

    4. HOW TO ACCESS / USE A PACKAGE (3 WAYS)
       A. Import one class (Recommended):
          import com.javaclean.OOPS.OVERLOADING_TYPES.METHOD_OVERLOADING;

       B. Import all classes in a package (*):
          import com.javaclean.OOPS.*;   // Note: does NOT import subpackages!

       C. Fully qualified name (no import — great when two packages have the SAME class name):
          com.javaclean.OOPS.Car c1 = new com.javaclean.OOPS.Car();
          com.javaclean.WEEKEND_TESTS.Car c2 = new com.javaclean.WEEKEND_TESTS.Car();

    5. STANDARD IRL PRACTICE SYNTAX & WHY
       Syntax:
       com.<company>.<project>.<topic_or_layer>
       Example: com.google.gson, org.springframework.boot, com.javaclean.OOPS

       Why reverse domain?
       - Domain names (google.com, amazon.com) are globally unique.
       - Reversing them guarantees two companies/libraries never clash, even if
         both create a class named User, Payment, or Utils.

    6. INTERVIEW Q&A
       Q: What is a package in Java?
       A: A namespace that organises classes/interfaces and prevents naming conflicts.

       Q: Which package is imported automatically in every Java file?
       A: java.lang (contains System, String, Math, etc.).

       Q: Does `import pkg.*;` import subpackages?
       A: No, it only imports classes directly inside `pkg`.
    */

    public static void main(String[] args) {
        // Short demo: using a class imported from another custom package
        System.out.println("Current package : " + CUSTOM_PACKAGE.class.getPackageName());
        System.out.println("Imported class  : " + METHOD_OVERLOADING.class.getName());
    }
}

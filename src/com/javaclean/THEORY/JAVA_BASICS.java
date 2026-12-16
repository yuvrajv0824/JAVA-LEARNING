package com.javaclean.THEORY;

import java.util.Scanner;            // specific class import
import static java.lang.Math.sqrt;   // static import (use sqrt() without Math.)

public class JAVA_BASICS {

    /*
       JAVA BASICS — COMPLETE GUIDE (BEGINNER TO INTERVIEW)

    1. WHAT IS JAVA?
       - High-level, object-oriented, statically-typed programming language.
       - Created by James Gosling at Sun Microsystems (1995), now maintained by Oracle.
       - Core philosophy: WORA ("Write Once, Run Anywhere").

       Key Features:
       - Platform Independent : Same .class bytecode runs on Windows, Mac, Linux.
       - Object-Oriented      : Code organised around classes & objects.
       - Strongly Typed       : Every variable has a fixed type checked at compile time.
       - Automatic Memory     : Garbage Collector frees unused objects automatically.
       - Secure & Robust      : No raw pointer arithmetic; bytecode verified before running.
       - Multithreaded        : Built-in support for running tasks concurrently.

    2. JDK vs JRE vs JVM (HOW THEY FIT TOGETHER)
       JDK (Java Development Kit) = JRE + Development Tools (javac, java, jar, javadoc)
         └── Used by developers to WRITE and COMPILE Java code.

       JRE (Java Runtime Environment) = JVM + Core Class Libraries (java.lang, java.util, etc.)
         └── Used to RUN compiled Java programs.

       JVM (Java Virtual Machine)
         └── The engine that actually executes .class bytecode on your OS.
         └── Note: Java is platform-independent, but the JVM is platform-dependent
             (Windows has a Windows JVM, Linux has a Linux JVM).

    3. HOW A .JAVA FILE COMPILES & EXECUTES (STEP BY STEP)
       Step 1: You write source code in `FileName.java`.
       Step 2: `javac` (Compiler) checks syntax/types and compiles it into `FileName.class`
               (Bytecode — intermediate instructions, NOT machine code yet).
       Step 3: `java` launches the JVM:
               a) ClassLoader       -> loads `.class` files into JVM memory.
               b) Bytecode Verifier -> checks code is safe & valid.
               c) Execution Engine  -> Interpreter + JIT (Just-In-Time) Compiler
                  turns hot bytecode into native machine code for fast execution.
               d) Garbage Collector -> cleans unreachable objects from Heap memory.

    4. JAVA IMPORTS & STANDARD PACKAGES
       - `java.lang` is imported AUTOMATICALLY in every Java file
         (System, String, Math, Object, Integer, Exception, Thread).
       - Other built-in packages must be imported:
         * `java.util` -> Scanner, Arrays, ArrayList, HashMap, Collections
         * `java.io`   -> File, InputStream, OutputStream, BufferedReader
         * `java.time` -> LocalDate, LocalTime, LocalDateTime
         * `java.net`  -> Socket, URL, HttpClient

       Import Styles:
       - Single class : `import java.util.Scanner;`        (Recommended)
       - Wildcard     : `import java.util.*;`              (All classes in package, not subpackages)
       - Static import: `import static java.lang.Math.*;`  (Call `sqrt(16)` directly)

    5. JVM MEMORY BASICS (COMMON INTERVIEW TOPIC)
       - Stack Memory   : Stores method call frames, local variables, and object references (LIFO, fast).
       - Heap Memory    : Stores actual objects and instance variables (shared, managed by GC).
       - Method Area / Metaspace : Stores class definitions, static variables, and method bytecode.

    6. MAIN METHOD EXPLAINED
       `public static void main(String[] args)`
       - `public`        : JVM can call it from outside the class.
       - `static`        : JVM calls it without creating an object of the class first.
       - `void`          : Returns nothing to the JVM.
       - `main`          : Fixed entry-point method name the JVM looks for.
       - `String[] args` : Command-line arguments passed when starting the program.

    7. INTERVIEW Q&A (QUICK REVISION)
       Q: Why is Java both compiled and interpreted?
       A: `javac` compiles .java -> .class bytecode; the JVM interprets (and JIT-compiles)
          that bytecode at runtime.

       Q: What is the JIT (Just-In-Time) compiler?
       A: A part of the JVM that compiles frequently run bytecode into native machine
          code at runtime for high performance.

       Q: Difference between Stack and Heap?
       A: Stack holds local variables/method calls per thread; Heap holds objects shared
          across the app and cleaned by Garbage Collection.

       Q: Can we overload `main`?
       A: Yes, but the JVM always starts execution from `public static void main(String[] args)`.
    */

    public static void main(String[] args) {
        System.out.println("Java Version : " + System.getProperty("java.version"));
        System.out.println("OS Name      : " + System.getProperty("os.name"));
        System.out.println("Static import sqrt(25) = " + sqrt(25));

        // Using java.util.Scanner (imported above)
        Scanner sc = new Scanner("Java");
        System.out.println("Scanner read : " + sc.next());
        sc.close();
    }
}

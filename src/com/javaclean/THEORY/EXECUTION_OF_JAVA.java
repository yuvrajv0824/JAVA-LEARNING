package com.javaclean.THEORY;

public class EXECUTION_OF_JAVA {

    /*
       EXECUTION OF A .JAVA FILE

    1. HOW JAVA RUNS CODE (PIPELINE)
       .java (Source code)
         -> javac (Java Compiler)
         -> .class (Bytecode — platform independent)
         -> JVM (Java Virtual Machine — runs bytecode on your OS)
         -> Output

    2. WAY 1: TERMINAL / COMMAND LINE WAY (3 PRACTICAL METHODS)
       A. Fastest 1-command run from project root / src (Java 11+):
          From `JAVA-clean\src>`:
            java com\javaclean\FUNDAMENTALS\DATATYPES.java
          When to use: Quick single-file tests. Compiles in memory, leaves NO .class clutter.

       B. Short filename run (`cd` into the file's folder first):
          cd com\javaclean\FUNDAMENTALS
          java DATATYPES.java
          When to use: When testing multiple files in the same folder without typing full paths.

       C. Formal 2-step compile & run (for packaged / multi-file projects):
          From `JAVA-clean>` (project root):
            javac -d out -sourcepath src src\com\javaclean\THEORY\CUSTOM_PACKAGE.java
            java -cp out com.javaclean.THEORY.CUSTOM_PACKAGE
          From `JAVA-clean\src>`:
            javac -d ..\out com\javaclean\FUNDAMENTALS\DATATYPES.java
            java -cp ..\out com.javaclean.FUNDAMENTALS.DATATYPES
          When to use: When one file imports another class in your project, or when
                       you want compiled .class files cleanly separated into `out/`.
          Flags: `-d out` (output folder), `-cp out` (classpath root), `-sourcepath src`.

       COMMON MISTAKES TO AVOID:
       - `javac DATATYPES`      -> Wrong: missing `.java` extension.
       - `javac DATATYPES.java` -> Wrong if you are in `src\`, not in `FUNDAMENTALS\`.
       - `java DATATYPES`       -> Wrong when file has a `package`; must use `-cp out package.ClassName`.

    3. WAY 2: IDE BUTTON WAY (IntelliJ IDEA)
       How:
       - Click the green Play (▶) button in the gutter next to `public static void main`
         or press Shift + F10 (Run) / Ctrl + Shift + F10 (Run current file).

       What IntelliJ does behind the scenes:
       - Automatically runs `javac` and saves .class files into `out/production/<project>/`.
       - Automatically runs `java -cp out/production/<project> package.ClassName`.
       - Shows output in the Run console at the bottom.

    4. INTERVIEW Q&A
       Q: What is the difference between `javac` and `java`?
       A: `javac` compiles .java source code into .class bytecode; `java` launches
          the JVM to execute that bytecode.

       Q: Why is Java called "Write Once, Run Anywhere"?
       A: `javac` produces OS-independent bytecode (.class), and any OS with a JVM
          can run that same bytecode.

       Q: Can a Java program run without `main`?
       A: No (since Java 7+, the JVM requires `public static void main(String[] args)`
          as the entry point for standalone applications).
    */

    public static void main(String[] args) {
        System.out.println("Running: " + EXECUTION_OF_JAVA.class.getName());
        System.out.println("Java version: " + System.getProperty("java.version"));
    }
}

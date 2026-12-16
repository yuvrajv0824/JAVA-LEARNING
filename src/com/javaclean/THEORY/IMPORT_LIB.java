package com.javaclean.THEORY;

import java.time.LocalDate;       // specific class from java.time
import java.util.Arrays;          // specific class from java.util
import static java.lang.Math.PI;  // static import (use PI without Math.)

public class IMPORT_LIB {

    /*
       JAVA IMPORTS & BUILT-IN LIBRARIES (QUICK REFERENCE)

    1. WHAT IS `import` & WHY USE IT?
       What:
       Tells the compiler where to find classes/interfaces from other packages
       (built-in JDK libraries or your own custom packages).

       Why:
       - Avoids typing full names like `java.util.Scanner` every time.
       - Keeps code clean and readable.
       - Compile-time only: `import` does NOT copy code or make your program slower.

    2. HOW TO USE `import` (4 WAYS)
       A. Specific class (Recommended):
          import java.util.Scanner;

       B. Wildcard (`*` = all classes directly inside that package):
          import java.util.*;         // Note: does NOT import subpackages!

       C. Static import (import static methods/constants directly):
          import static java.lang.Math.*;
          // Now use `sqrt(16)` or `PI` instead of `Math.sqrt(16)` / `Math.PI`.

       D. No import (Fully Qualified Name — used when 2 packages have the SAME class name):
          java.util.Date d1 = new java.util.Date();
          java.sql.Date  d2 = new java.sql.Date(0L);

    3. BUILT-IN JAVA PACKAGES (LIBRARIES) & WHAT COMES UNDER EACH

       A. `java.lang`  [AUTO-IMPORTED — never need to write `import java.lang.*;`]
          - Core language classes:
            String, System, Object, Math, Thread, Exception,
            Wrapper classes (Integer, Double, Boolean)
          - Example: `System.out.println("Hi".toUpperCase());`

       B. `java.util`  [Utilities, Input, Collections]
          - Input & helpers : Scanner, Random, Arrays, Collections
          - Collections     : ArrayList, LinkedList, HashMap, HashSet
          - Example: `Arrays.sort(arr);`

       C. `java.time`  [Modern Date & Time — Java 8+]
          - LocalDate, LocalTime, LocalDateTime, Period, DateTimeFormatter
          - Example: `LocalDate.now();`

       D. `java.io` & `java.nio.file`  [Files & Streams]
          - `java.io`       : File, FileReader, FileWriter, BufferedReader
          - `java.nio.file` : Path, Files
          - Example: `Files.readString(Path.of("notes.txt"));`

       E. `java.math`  [Exact / Large Numbers]
          - BigDecimal (exact money/currency math), BigInteger
          - Example: `new BigDecimal("19.99")`

       F. `java.net` & `java.net.http`  [Networking & APIs]
          - URL, Socket, HttpClient, HttpRequest, HttpResponse

       G. `java.sql`  [Databases / JDBC]
          - Connection, DriverManager, PreparedStatement, ResultSet

    4. INTERVIEW Q&A
       Q: Which package is imported automatically in every Java file?
       A: `java.lang`.

       Q: Does `import java.util.*;` slow down runtime or increase `.class` size?
       A: No. `import` is resolved at compile time; only classes actually used are loaded.

       Q: Does `import java.util.*;` import `java.util.concurrent` too?
       A: No. `*` only imports classes directly in `java.util`, not its subpackages.

       Q: How do you handle two classes with the same name (e.g., `Date`)?
       A: Import one (or neither) and use the fully qualified name for the other.
    */

    public static void main(String[] args) {
        int[] nums = {5, 2, 9, 1};
        Arrays.sort(nums); // from java.util

        System.out.println("Sorted (java.util.Arrays) : " + Arrays.toString(nums));
        System.out.println("Today  (java.time)        : " + LocalDate.now());
        System.out.println("PI     (static import)    : " + PI);
    }
}

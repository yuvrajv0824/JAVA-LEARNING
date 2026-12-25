package com.javaclean.OOPS;
/*
1. DIAGRAM
      F (Father)        M (Mother)
         \             /
          \           /
           v         v
       C (implements F, M)
       [2 Parents -> 1 Child]

2. WHY IT BLOCKS & HOW TO SOLVE
Java prohibits multiple inheritance of classes (class C extends F, M)
to prevent ambiguity in both behavior and object state (Diamond Problem):
- Method ambiguity: If F and M are classes and both define a concrete
  genes() method with different bodies, calling obj.genes() on C leaves
  the compiler unable to decide which implementation to run.
- State & constructor ambiguity: Classes hold instance fields and
  constructors. Extending two classes would duplicate parent state in
  memory and make constructor chaining via super() ambiguous.

How to solve it:
Use interfaces instead of classes. Interfaces cannot hold constructors
or mutable instance fields, removing state conflicts entirely.
- Abstract methods: F and M only declare method signatures; C supplies
  the single concrete implementation with zero conflict.
- Default methods (Java 8+): If F and M both define a default genes()
  method, the compiler forces C to override genes() and explicitly
  call F.super.genes() and M.super.genes() to resolve the clash.

3. INTERFACE, EXTENDS & IMPLEMENTS (WHAT, WHY & USAGE)
- interface:
  What: A pure contract/provider blueprint (no constructors, no mutable
        instance fields). Never uses 'class' or 'implements' on itself.
  Why : Separates capability from state so a class can adopt multiple
        behaviors without causing the Diamond Problem.
  Use : interface F { default void genes() { ... } }

- extends:
  What: Inheritance keyword used strictly between the SAME type.
  Why : Builds an "is-a" hierarchy while keeping single-parent safety
        for classes.
  Use : class Child extends Parent          (1 parent max)
        interface Sub extends ParentA, ParentB (multiple allowed)

- implements:
  What: Keyword used by a class to adopt one or more interfaces.
  Why : Allows one class to fulfill multiple contracts safely.
  Use : class C implements F, M

4. NOTES
- Visibility: Interface methods are implicitly public. When C overrides
  genes(), it MUST be marked 'public' (omitting it narrows visibility
  to package-private and causes a compile-time error).
- Return type: Always include 'void' (public void genes()).
- Keyword order: When combining both, 'extends' MUST come before
  'implements' -> class C extends Parent implements F, M
- Variables: Any field inside an interface is implicitly
  public static final (a compile-time constant, not instance state).
- Obligation: A concrete class implementing F and M must implement all
  unimplemented abstract methods from both; otherwise mark the class
  as 'abstract'.
*///donation class  dont need to add class keyword interface acts as one so

// 1. Provider / Giver interface F (Father)
interface F {
    default void genes() {
        System.out.println("F - Father");
        System.out.println("Body from Father");
    }
}

// 2. Provider / Giver interface M (Mother)
interface M {
    default void genes() {
        System.out.println("M - Mother");
        System.out.println("Face from Mother");
    }
}

// 3. Receiver / Child class C combines both F and M
class C implements F, M {
    public void genes() {
        F.super.genes(); // explicitly invokes F's default method
        M.super.genes(); // explicitly invokes M's default method
        System.out.println("C - Child");
        System.out.println("Combined body and face from both P's ");
    }
}
public class MULTIPLE_INHERT {
    public static void main(String[] args) {

        System.out.println("MULTIPLE INHERT A,B->C \n");
        C obj = new C();
        obj.genes();
    }
}
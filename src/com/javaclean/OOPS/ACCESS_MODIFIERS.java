// Custom package under one topic
package com.javaclean.OOPS;

public class ACCESS_MODIFIERS {

    /*
    Access Modifiers:
    Used to control the visibility and accessibility
    of classes, variables, constructors and methods.

    Types:
    1. Public
    2. Protected
    3. Default
    4. Private

    Modifier    Same class Same package   Different package (subclass)   Different package (non-subclass)
    public           Yes        Yes                  Yes                     Yes
    protected        Yes        Yes                  Yes                     No
    Default          Yes        Yes                  No                      No
    private          Yes        No                   No                      No
    */

    public static void main(String[] args) {

        AccessDemo a1 = new AccessDemo();

        // Public can be accessed from anywhere
        System.out.println("Public Marks: " + a1.publicMarks);
        a1.publicMethod();

        // Changing public variable
        a1.publicMarks = 50;
        System.out.println("Updated Public Marks: " + a1.publicMarks);

        // Protected can be accessed within the same package
        System.out.println("Protected Marks: " + a1.protectedMarks);
        a1.protectedMethod();

        // Changing protected variable
        a1.protectedMarks = 60;
        System.out.println("Updated Protected Marks: " + a1.protectedMarks);

        // Default can be accessed within the same package
        System.out.println("Default Marks: " + a1.defaultMarks);
        a1.defaultMethod();

        // Changing default variable
        a1.defaultMarks = 70;
        System.out.println("Updated Default Marks: " + a1.defaultMarks);

        // Private cannot be accessed directly outside its class
        // System.out.println(a1.privateMarks); // Error
        // a1.privateMethod(); // Error

        // Calling private method through a public method
        a1.showPrivate();

        // Modifying private variable through a public method
        a1.setPrivateMarks(90);

        // Displaying updated private variable
        a1.showPrivate();

    }
}

// Separate class in the same file
class AccessDemo {

    // Public: Accessible from anywhere
    public int publicMarks = 40;

    public void publicMethod() {
        //all places
        System.out.println("This is Public Method: " + publicMarks);
    }

    // Protected: Accessible within the same package
    // Also accessible in subclasses of different packages
    protected int protectedMarks = 20;

    protected void protectedMethod() {
        //Same package + subclasses
        System.out.println("This is Protected Method: " + protectedMarks);
    }

    // Default: Accessible only within the same package
    // No access modifier is written here
    int defaultMarks = 30;

    void defaultMethod() {
        //Same package only
        System.out.println("This is Default Method: " + defaultMarks);
    }

    // Private: Accessible only within the same class
    private int privateMarks = 10;

    private void privateMethod() {
        //Private Same class only
        System.out.println("This is Private Method: " + privateMarks);
    }

    // Public method used to access the private method
    public void showPrivate() {
        System.out.println("Private Marks: " + privateMarks);
        privateMethod();
    }

    // Public method used to modify private variable
    public void setPrivateMarks(int marks) {
        privateMarks = marks;
    }

}

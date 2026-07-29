// 3.	Define a Java class named VisibilityExample with the following attributes and methods:
// Attributes:
//     A public integer variable named publicVariable, initialized to 10.
//     A private integer variable named privateVariable, initialized to 20.
// Methods:
//     A public method named publicMethod() that prints "This is a public method."
//     A private method named privateMethod() that prints "This is a private method."
//     In a separate Java class named Main, write the main method to demonstrate accessing the members of the VisibilityExample class:
//     Create an object of the VisibilityExample class.
//     Access and print the value of the public variable publicVariable.
//     Call the public method publicMethod().
//     Attempt to access the private variable privateVariable and call the private method privateMethod() in tne Main class. 
//     Note: attempting to do so will result in a compilation error.

class VisibilityExample{
    public int publicVariable = 10;
    int privateVariable=20;
    public void publicMethod(){
        System.out.println("This is a public method.");
    }
    void privateMethod(){
        System.out.println("This is a private method.");
    }
}
public class Main {
    public static void main(String[]args) {
        System.out.println("Anchitha.R.Pai CSE-C 23256");
        VisibilityExample obj = new VisibilityExample();
        System.out.println("public variable:"+ obj.publicVariable);
        System.out.println("private Variable:"+ obj.privateVariable);
        obj.publicMethod();
        obj.privateMethod();   
    }   
}



// 2.	Write a java program with class named “MyClass”, with a static variable “count” of “int” type, initialized to “0” and a constant variable “PI” of type “double” initialized to 3.14159 as attributes of that class. Now define a constructor for “MyClass” that increments the “count” variable each time an object of “MyClass” is created.Finally print the final values of  “count” and “PI” variables.
class MyClass{
    static int count = 0;
    final double PI = 3.14159;

public MyClass(){
    count++;
//constructor
}
public static void main(String[]args){
    System.out.println("Anchitha CSE-C 23256");
    MyClass obj1 = new MyClass();
    // MyClass obj2 = new MyClass();
    // MyClass obj3 = new MyClass();
    System.out.println("count:" +MyClass.count);
    System.out.println("PI:"+obj1.PI);

}
}

// 15.	A superclass named “Shapes” has a method called “area()”. Subclasses of “Shapes” can be “Triangle”, “circle”, “Rectangle”, etc. Each subclass has its own way of calculating area. Using base class as Shapes with subclasses triangle, circle and rectangle, use overriding polymorphism and find the area for each shape.
class Shapes { //15   
    public double area() {
        return 0.0; 
    }
}
// Subclass Triangle
class Triangle extends Shapes {
    private double base;
    private double height;
    // Constructor
    public Triangle(double base, double height) {
        this.base = base;
        this.height = height;
    }
    // Overriding area method 
    @Override
    public double area() {
        return 0.5 * base * height;
    }
}
// Subclass Circle
class Circle extends Shapes {
    private double radius;
    // Constructor
    public Circle(double radius) {
        this.radius = radius;
    }
    // Overriding area method
    @Override
    public double area() {
        return Math.PI * radius * radius;
    }
}
// Subclass Rectangle
class Rectangle extends Shapes {
    private double length;
    private double width;
    // Constructor
    public Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }
    // Overriding area method 
    @Override
    public double area() {
        return length * width;
    }
}
public class jc13 {
    public static void main(String[] args) {
        System.out.println("Anchitha CSE-C 23256");      
        Triangle triangle = new Triangle(5, 8);
        Circle circle = new Circle(4);
        Rectangle rectangle = new Rectangle(6, 9);        
        System.out.println("Area of Triangle: " + triangle.area());
        System.out.println("Area of Circle: " + circle.area());
        System.out.println("Area of Rectangle: " + rectangle.area());
    }
}

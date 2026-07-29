import java.util.Scanner;
abstract class GeometricObject {
    private String color;
    private boolean filled;
    public GeometricObject() {
        this.color = "white";
        this.filled = false;
    }
    public GeometricObject(String color, boolean filled) {
        this.color = color;
        this.filled = filled;
    }
    public String getColor() {
        return color;
    }
    public void setColor(String color) {
        this.color = color;
    }
    public boolean isFilled() {
        return filled;
    }
    public void setFilled(boolean filled) {
        this.filled = filled;
    }
    @Override
    public String toString() {
        return "Color: " + color + ", Filled: " + filled;
    }
    public abstract double getArea();
    public abstract double getPerimeter();
}
class Triangle extends GeometricObject {
    private double side1;
    private double side2;
    private double side3;
    public Triangle(double side1, double side2, double side3) {
        this.side1 = side1;
        this.side2 = side2;
        this.side3 = side3;
    }
    public double getSide1() {
        return side1;
    }
    public void setSide1(double side1) {
        this.side1 = side1;
    }
    public double getSide2() {
        return side2;
    }
    public void setSide2(double side2) {
        this.side2 = side2;
    }
    public double getSide3() {
        return side3;
    }
    public void setSide3(double side3) {
        this.side3 = side3;
    }
@Override
    public double getArea() {
        double s = (side1 + side2 + side3) / 2;
        return Math.sqrt(s * (s - side1) * (s - side2) * (s - side3));
    }
    @Override
    public double getPerimeter() {
        return side1 + side2 + side3;
    }
    @Override
    public String toString() {
        return "Triangle: side1 = " + side1 + ", side2 = " + side2 + ", side3 = " + side3 + ", " + super.toString();
    }
}
class jc29 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Anchitha CSE-C 23256");
        System.out.print("Enter side 1 of the triangle: ");
        double side1 = scanner.nextDouble();
        System.out.print("Enter side 2 of the triangle: ");
        double side2 = scanner.nextDouble();
        System.out.print("Enter side 3 of the triangle: ");
        double side3 = scanner.nextDouble();
        System.out.print("Enter the color of the triangle: ");
        String color = scanner.next();
        System.out.print("Is the triangle filled? (true/false): ");
        boolean filled = scanner.nextBoolean();
        Triangle triangle = new Triangle(side1, side2, side3);
        triangle.setColor(color);
        triangle.setFilled(filled);
        System.out.println("Area: " + triangle.getArea());
        System.out.println("Perimeter: " + triangle.getPerimeter());
        System.out.println("Color: " + triangle.getColor());
        System.out.println("Filled: " + triangle.isFilled());
        scanner.close();
    }
}

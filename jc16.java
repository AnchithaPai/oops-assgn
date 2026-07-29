abstract class Shape3D { //18  
    public abstract double calculateVolume();
    public abstract double calculateSurfaceArea();
}
class Sphere extends Shape3D {
    private double radius;
    public Sphere(double radius) {
        this.radius = radius;
    }
    @Override
    public double calculateVolume() {
        return (4.0 / 3.0) * Math.PI * Math.pow(radius, 3);
    }
    @Override
    public double calculateSurfaceArea() {
        return 4 * Math.PI * Math.pow(radius, 2);
    }
}
class Cube extends Shape3D {
    private double sideLength;
    public Cube(double sideLength) {
        this.sideLength = sideLength;
    }
    @Override
    public double calculateVolume() {
        return Math.pow(sideLength, 3);
    }
    @Override
    public double calculateSurfaceArea() {
        return 6 * Math.pow(sideLength, 2);
    }
}
public class jc16 {
    public static void main(String[] args) {
        System.out.println("Anchitha CSE-C 23256");
        Sphere sphere = new Sphere(5);
        Cube cube = new Cube(4);
        System.out.println("Sphere Volume: " + sphere.calculateVolume());
        System.out.println("Sphere Surface Area: " + sphere.calculateSurfaceArea());
        System.out.println("Cube Volume: " + cube.calculateVolume());
        System.out.println("Cube Surface Area: " + cube.calculateSurfaceArea());
    }
}

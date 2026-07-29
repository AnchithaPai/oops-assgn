// 11.	Write a Java program to create a vehicle class hierarchy. The base class should be Vehicle, with subclasses Truck, Car and Motorcycle. Each subclass should have properties such as make, model, year, and fuel type. Implement methods for calculating fuel efficiency, distance travelled, and maximum speed.

class Vehicle { //11
    public String make;
    public String model;
    public int year;
    public String fueltype;
    public Vehicle(String make, String model, int year, String fueltype) {
        this.make = make;
        this.model = model;
        this.year = year;
        this.fueltype = fueltype;
        
    }    
    public double calculateFuelEfficiency(double distance, double fuelConsumed) {
        return distance / fuelConsumed;
    }    
    public double calculateDistance(double time, double speed) {
        return time * speed;
    }
    public double calculateMaxSpeed(double maxdistance, double time) {  
        return maxdistance / time;
    }
}
class Truck extends Vehicle {
    public Truck(String make, String model, int year, String fueltype) {
        super(make, model, year, fueltype);
        System.out.println("make of truck:" +make);
        System.out.println("model of truck:" +model);
        System.out.println("year of truck:" +year);
        System.out.println("fuel type of truck:" +fueltype);
    }   
}                                                                                                                                 
class Car extends Vehicle {
    public Car(String make, String model, int year, String fueltype) {
        super(make, model, year, fueltype);
        System.out.println("make of car:" +make);
        System.out.println("model of car:" +model);
        System.out.println("year of car:" +year);
        System.out.println("fuel type of car:" +fueltype);  
    } 
}
class Motorcycle extends Vehicle {
    public Motorcycle(String make, String model, int year, String fueltype) {
        super(make, model, year, fueltype);
        System.out.println("make of motorcycle:" +make);
        System.out.println("model of motorcycle:" +model);
        System.out.println("year of motorcycle:" +year);
        System.out.println("fuel of motorcycle:" +fueltype);
    }
}
public class jc9 {
    public static void main(String[] args) {
        System.out.println("Anchitha CSE-C 23256 ");
        Truck truck = new Truck("Ford", "F150", 2022, "Diesel");
        System.out.println("Truck max speed: " + truck.calculateMaxSpeed(100.0,10.0) + " mph");
        System.out.println("Truck Distance: " + truck.calculateDistance(3.0,5.0) + " mph");
        System.out.println("Truck FuelEfficiency: " + truck.calculateFuelEfficiency(4.0,2.0) + " mph");
        Car car = new Car("Toyota", "Camry", 2023, "Gasoline");
        System.out.println("Car max speed: " + car.calculateMaxSpeed(160.0,2.0) + " mph");
        System.out.println("Car Distance: " + car.calculateDistance(2.0,4.0) + " mph");
        System.out.println("Car FuelEfficiency: " + car.calculateFuelEfficiency(4.0,2.0) + " mph");
        Motorcycle motorcycle = new Motorcycle("Harley-Davidson", "Sportster", 2024, "Gasoline");
        System.out.println("Motorcycle max speed: " + motorcycle.calculateMaxSpeed(270.0,3.0) + " mph");
        System.out.println("Motorcycle Distance: " + motorcycle.calculateDistance(3.0,6.0) + " mph");
        System.out.println("Motorcycle FuelEfficiency: " + motorcycle.calculateFuelEfficiency(4.0,2.0) + " mph");
       }
     }




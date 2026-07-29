// 13.	Create a calculator using the operations including addition, subtraction, multiplication and division using multi-level inheritance and display the desired output.

class Calculator { //13
    // Method to perform addition
    public double add(double num1, double num2) {
        return num1 + num2;
    }
    // Method to perform subtraction
    public double subtract(double num1, double num2) {
        return num1 - num2;
    }
}
// Subclass AdvancedCalculator extending Calculator
class AdvancedCalculator extends Calculator {
    // Method to perform multiplication
    public double multiply(double num1, double num2) {
        return num1 * num2;
    }
}
class AdvancedCalculator1 extends AdvancedCalculator{
    // Method to perform division
    public double divide(double num1, double num2) {
        if (num2 != 0) {
            return num1 / num2;
        }
        else {
            System.out.println("Error: Division by zero.");
            return Double.NaN; // Not a number
        }
    }
}
public class jc11 {
    public static void main(String[] args) {
        // Creating an Object of AdvancedCalculator
        AdvancedCalculator1 calculator = new AdvancedCalculator1();
        // addition
        double sum = calculator.add(10, 2);
        System.out.println("Sum: " + sum);
        //subtraction
        double difference = calculator.subtract(14,3);
        System.out.println("Difference: " + difference);
        //  multiplication
        double product = calculator.multiply(5,2);
        System.out.println("Product: " + product);
        //  division
        double quotient = calculator.divide(10, 5);
        System.out.println("Quotient: " + quotient);     
    }
}

// 14.	Consider a software system for a company that manages its employees. The company categorizes its employees into two primary types: RegularEmployee and Manager. Both types of employees share common attributes such as name and employee ID, but managers have   attributes such as a bonus. You are tasked with designing the Java classes for this scenario and add up the salary for each type.

class Employee { //14
    private String name;
    private int employeeID;
    private double salary;
    // Constructor
    public Employee(String name, int employeeID, double salary) {
        this.name = name;
        this.employeeID = employeeID;
        this.salary = salary;
    }
    // Method to get salary
    public double getSalary() {
        return salary;
    }
}
// RegularEmployee subclass
class RegularEmployee extends Employee {
    // Constructor
    public RegularEmployee(String name, int employeeID, double salary) {
        super(name, employeeID, salary);
    }                                                                                                                               
}
// Manager subclass
class Manager extends Employee {
    private double bonus;
    // Constructor
    public Manager(String name, int employeeID, double salary, double bonus) {
        super(name, employeeID, salary);
        this.bonus = bonus;
    }
    // Override getSalary method to include bonus
    @Override
    public double getSalary() {
        return super.getSalary() + bonus;
    }
}
public class jc12 {
    public static void main(String[] args) {
        System.out.println("Anchitha CSE-C 23256");
        // Creating instances of RegularEmployee and Manager
        RegularEmployee regularEmployee = new RegularEmployee("John Doe", 1001, 50000);
        Manager manager = new Manager("Alice Smith", 2001, 80000, 10000);
        // Calculating total salary for RegularEmployee
        double regularEmployeeSalary = regularEmployee.getSalary();
        System.out.println("Regular Employee Salary: $" + regularEmployeeSalary);
        // Calculating total salary for Manager
        double managerSalary = manager.getSalary();
        System.out.println("Manager Salary: $" + managerSalary);
    }
}

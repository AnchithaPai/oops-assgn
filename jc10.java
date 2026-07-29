// 12.	Write a Java program to create a class called Employee with methods called work () and getSalary(). Create a subclass called HRManager that overrides the work() method and adds a new method called addEmployee().

class Employee {//12
    private double salary;
    // Constructor
    public Employee(double salary) {
        this.salary = salary;
    }
    // Method to perform work
    public void work() {
        System.out.println("java developer");
    }
    // Method to get salary
    public double getSalary() {
        return salary;
    }
}
// Subclass HRManager
class HRManager extends Employee {
    private String EmployeeName;
    private double EmployeeSalary;
    // Constructor
    public HRManager(double salary,String EmployeeName,double EmployeeSalary) {
        super(salary);
        this.EmployeeName=EmployeeName;
        this.EmployeeSalary=EmployeeSalary;
    }
    // Overridden work method
    @Override
    public void work() {
        System.out.println("HR Manager.");
    }
    // New method to add employee
    public void addEmployee() {
        System.out.println("HR Manager is adding a new employee.");
        System.out.println("Employee Name: "+EmployeeName);
        System.out.println("Employee salary: "+EmployeeSalary);
    }
}
public class jc10 {
    public static void main(String[] args) {
        System.out.println("Anchitha CSE-C 23256 ");
        // Creating an instance of Employee
        Employee emp = new Employee(500000);
        emp.work();
        System.out.println("Employee Salary: $" + emp.getSalary());
        // Creating an instance of HRManager
        HRManager hrManager = new HRManager(50000,"mahesh",70000);
        hrManager.work(); // Overrides the work method in Employee
        System.out.println("HR Manager Salary: $" + hrManager.getSalary());
        hrManager.addEmployee(); // Calls the new method in HRManager
    }
}

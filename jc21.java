class Employee { //21
    private String name;
    private String address;
    private double salary;
    private String jobTitle;
    public Employee(String name, String address, double salary, String jobTitle) {
        this.name = name;
        this.address = address;
        this.salary = salary;
        this.jobTitle = jobTitle;
    }
    public double calculateBonus() {
        return 0.05 * salary;
    }
    public void generatePerformanceReport() {
        System.out.println("Performance report for " + name + ": Excellent");
    }
    public String getName() {
        return name;
    }
    public String getAddress() {
        return address;
    }
    public double getSalary() {
        return salary;
    }

    public String getJobTitle() {
        return jobTitle;
    }
}
class Manager extends Employee {
    public Manager(String name, String address, double salary,String jobTitle) {
        super(name, address, salary,jobTitle);
    }
    @Override
    public double calculateBonus() {
        return 0.1 * getSalary(); 
    }

    @Override
    public void generatePerformanceReport() {
        System.out.println("Performance report for Manager " + getName() + ": Good");
    }
    public void manageProjects() {
        System.out.println("Project management by " + getJobTitle() + ": In progress");
    }
}
class Developer extends Employee {
    public Developer(String name, String address, double salary,String jobTitle) {
        super(name, address, salary,jobTitle);
    }
    @Override
    public double calculateBonus() {
        return 0.08 * getSalary(); 
    }
    @Override
    public void generatePerformanceReport() {
        System.out.println("Performance report for Developer " + getName() + ": Satisfactory");
    }
    public void manageProjects() {
        System.out.println("Project management by " + getJobTitle() + ": In progress");
    }
}
class Programmer extends Employee {
    public Programmer(String name, String address, double salary , String jobTitle) {
        super(name, address, salary, jobTitle);
    }
    @Override
    public double calculateBonus() {
        return 0.06 * getSalary(); 
    }
    @Override
    public void generatePerformanceReport() {   
        class Employee { //21
            private String name;
            private String address;
            private double salary;
            private String jobTitle;        
            public Employee(String name, String address, double salary, String jobTitle) {
                this.name = name;
                this.address = address;
                this.salary = salary;
                this.jobTitle = jobTitle;
            }
            public double calculateBonus() {
                return 0.05 * salary;
            }
            public void generatePerformanceReport() {
                System.out.println("Performance report for " + name + ": Excellent");
            }
            public String getName() {
                return name;
            }
            public String getAddress() {
                return address;
            }
            public double getSalary() {
                return salary;
            }
        
            public String getJobTitle() {
                return jobTitle;
            }
        }        
        class Manager extends Employee {
            public Manager(String name, String address, double salary,String jobTitle) {
                super(name, address, salary,jobTitle);
            }
            @Override
            public double calculateBonus() {
                return 0.1 * getSalary(); 
            }
            @Override
            public void generatePerformanceReport() {
                System.out.println("Performance report for Manager " + getName() + ": Good");
            }
            public void manageProjects() {
                System.out.println("Project management by " + getJobTitle() + ": In progress");
            }
        }
        class Developer extends Employee {
            public Developer(String name, String address, double salary,String jobTitle) {
                super(name, address, salary,jobTitle);
            }
            @Override
            public double calculateBonus() {
                return 0.08 * getSalary(); 
            }
            @Override
            public void generatePerformanceReport() {
                System.out.println("Performance report for Developer " + getName() + ": Satisfactory");
            }
            public void manageProjects() {
                System.out.println("Project management by " + getJobTitle() + ": In progress");
            }
        }      
        class Programmer extends Employee {
            public Programmer(String name, String address, double salary , String jobTitle) {
                super(name, address, salary, jobTitle);
            }
            @Override
            public double calculateBonus() {
                return 0.06 * getSalary(); 
            }
            @Override
            public void generatePerformanceReport() {
            
                System.out.println("Performance report for Programmer " + getName() + ": Needs improvement");
            }
            public void manageProjects() {
               System.out.println("Project management by " + getJobTitle() + ": In progress");
            }
        }
        
        class jc21 {
            public static void main(String[] args) {
                // Creating instances of Manager, Developer, and Programmer
                System.out.println("Mahathi CSE-A 23052");
        Manager manager = new Manager("John Doe", "123 Main St", 60000,"Manager");
                Developer developer = new Developer("Jane Smith", "456 Oak Ave", 50000, "developer");
                Programmer programmer = new Programmer("Alex Johnson", "789 Elm Rd", 40000,"programmer");
        System.out.println("Employee Details:");
                System.out.println("Name: " + manager.getName());
                System.out.println("Address: " + manager.getAddress());
                System.out.println("Salary: $" + manager.getSalary());
                System.out.println("Job Title: " + manager.getJobTitle());
        
            System.out.println("Bonus: $" + manager.calculateBonus());
                manager.generatePerformanceReport();
                manager.manageProjects();
                System.out.println();
               
                System.out.println("Name: " + developer.getName());
                System.out.println("Address: " + developer.getAddress());
                System.out.println("Salary: $" + developer.getSalary());
                System.out.println("Job Title: " + developer.getJobTitle());
                System.out.println("Bonus: $" + developer.calculateBonus());
                developer.generatePerformanceReport();
                developer.manageProjects();
                System.out.println();
               
                System.out.println("Name: " + programmer.getName());
                System.out.println("Address: " + programmer.getAddress());
                System.out.println("Salary: $" + programmer.getSalary());
                System.out.println("Job Title: " + programmer.getJobTitle());
                System.out.println("Bonus: $" + programmer.calculateBonus());
                programmer.generatePerformanceReport();
                programmer.manageProjects();       
             }
        }
        System.out.println("Performance report for Programmer " + getName() + ": Needs improvement");
    }
    public void manageProjects() {
       System.out.println("Project management by " + getJobTitle() + ": In progress");
    }
}

public class jc21 {
    public static void main(String[] args) {
        // Creating instances of Manager, Developer, and Programmer
        System.out.println("Mahathi CSE-A 23052");
Manager manager = new Manager("John Doe", "123 Main St", 60000,"Manager");
        Developer developer = new Developer("Jane Smith", "456 Oak Ave", 50000, "developer");
        Programmer programmer = new Programmer("Alex Johnson", "789 Elm Rd", 40000,"programmer");
System.out.println("Employee Details:");
        System.out.println("Name: " + manager.getName());
        System.out.println("Address: " + manager.getAddress());
        System.out.println("Salary: $" + manager.getSalary());
        System.out.println("Job Title: " + manager.getJobTitle());

	System.out.println("Bonus: $" + manager.calculateBonus());
        manager.generatePerformanceReport();
        manager.manageProjects();
        System.out.println();
       
        System.out.println("Name: " + developer.getName());
        System.out.println("Address: " + developer.getAddress());
        System.out.println("Salary: $" + developer.getSalary());
        System.out.println("Job Title: " + developer.getJobTitle());
        System.out.println("Bonus: $" + developer.calculateBonus());
        developer.generatePerformanceReport();
        developer.manageProjects();
        System.out.println();
       
        System.out.println("Name: " + programmer.getName());
        System.out.println("Address: " + programmer.getAddress());
        System.out.println("Salary: $" + programmer.getSalary());
        System.out.println("Job Title: " + programmer.getJobTitle());
        System.out.println("Bonus: $" + programmer.calculateBonus());
        programmer.generatePerformanceReport();
        programmer.manageProjects();       
     }
}
                





	

class Student {
    private int student_id;
    private String student_name;
    private int grades;
    public Student(int student_id, String student_name ) {
        this.student_id = student_id;
        this.student_name = student_name;      
    }
    public int getStudent_id() {
        return student_id;
    }
    public void setStudent_id(int student_id) {
        this.student_id = student_id;
    }
    public String getStudent_name() {
        return student_name;
    }
    public void setStudent_name(String student_name) {
        this.student_name = student_name;
    }
    public void addGrade(int grade) {
        if (grade >= 0 && grade <= 100) {
            grades = grade;
            System.out.println("grade added sucessfully");
        } else {
            System.out.println("Invalid grade value. Grade must be between 0 and 100.");
        }
    }
public int getGrades() {
        return grades;
    }
    public static void main(String[] args) {
        System.out.println("Anchitha CSE-C 23256");
       Student student = new Student(1, "John Doe");
       student.addGrade(90);
       System.out.println("Student ID: " + student.getStudent_id());
       System.out.println("Student Name: " + student.getStudent_name());
       System.out.println("Grade: " + student.getGrades());
Student student1 = new Student(2, "Alex");
       student1.addGrade(60);
       System.out.println("Student ID: " + student1.getStudent_id());
       System.out.println("Student Name: " + student1.getStudent_name());
       System.out.println("Grade: " + student1.getGrades());
   }
}

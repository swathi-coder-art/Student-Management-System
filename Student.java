
public class Student extends Person {

    // Student-specific variables
    private int studentId;
    private String course;
    private double marks;

    // Constructor
    public Student(int studentId, String name, int age,
                   String course, double marks) {

        // Calling parent class constructor
        super(name, age);

        this.studentId = studentId;
        this.course = course;
        this.marks = marks;
    }

    // Getter for student ID
    public int getStudentId() {
        return studentId;
    }

    // Getter and setter for course
    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    // Getter and setter for marks
    public double getMarks() {
        return marks;
    }

    public void setMarks(double marks) {
        this.marks = marks;
    }

    // Polymorphism through method overriding
    @Override
    public void displayDetails() {

        System.out.println("------------------------------");
        System.out.println("Student ID : " + studentId);
        System.out.println("Name       : " + getName());
        System.out.println("Age        : " + getAge());
        System.out.println("Course     : " + course);
        System.out.println("Marks      : " + marks);
        System.out.println("------------------------------");
    }
}

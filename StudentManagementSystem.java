
import java.util.ArrayList;

public class StudentManagementSystem {

    // Store student objects using ArrayList
    private ArrayList<Student> students = new ArrayList<>();

    // Add a new student
    public void addStudent(Student student) {

        if (findStudentById(student.getStudentId()) != null) {
            System.out.println("Student ID already exists!");
            return;
        }

        students.add(student);
        System.out.println("Student added successfully!");
    }

    // Display all student records
    public void viewStudents() {

        if (students.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }

        System.out.println("\n===== STUDENT RECORDS =====");

        for (Student student : students) {
            student.displayDetails();
        }
    }

    // Search student using ID
    public Student findStudentById(int id) {

        for (Student student : students) {

            if (student.getStudentId() == id) {
                return student;
            }
        }

        return null;
    }

    // Update student information
    public void updateStudent(int id, String name,
                              int age, String course,
                              double marks) {

        Student student = findStudentById(id);

        if (student != null) {

            student.setName(name);
            student.setAge(age);
            student.setCourse(course);
            student.setMarks(marks);

            System.out.println("Student updated successfully!");

        } else {
            System.out.println("Student not found!");
        }
    }

    // Delete student using ID
    public void deleteStudent(int id) {

        Student student = findStudentById(id);

        if (student != null) {
            students.remove(student);
            System.out.println("Student deleted successfully!");
        } else {
            System.out.println("Student not found!");
        }
    }
}

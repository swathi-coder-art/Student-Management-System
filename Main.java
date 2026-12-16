
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Create Student Management System object
        StudentManagementSystem system =
                new StudentManagementSystem();

        int choice;

        // Display menu until user exits
        do {

            System.out.println("\n================================");
            System.out.println("    STUDENT MANAGEMENT SYSTEM");
            System.out.println("================================");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");
            System.out.println("================================");

            System.out.print("Enter your choice: ");

            if (!sc.hasNextInt()) {
                System.out.println("Please enter a valid number!");
                sc.nextLine();
                choice = 0;
                continue;
            }

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    // Add student
                    System.out.print("Enter Student ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Student Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Age: ");
                    int age = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Course: ");
                    String course = sc.nextLine();

                    System.out.print("Enter Marks: ");
                    double marks = sc.nextDouble();
                    sc.nextLine();

                    if (id <= 0 || age <= 0 ||
                        marks < 0 || marks > 100 ||
                        name.trim().isEmpty() ||
                        course.trim().isEmpty()) {

                        System.out.println("Invalid student details!");
                        break;
                    }

                    Student student = new Student(
                            id, name, age, course, marks);

                    system.addStudent(student);
                    break;

                case 2:
                    // View all students
                    system.viewStudents();
                    break;

                case 3:
                    // Search student
                    System.out.print("Enter Student ID: ");
                    id = sc.nextInt();
                    sc.nextLine();

                    Student found = system.findStudentById(id);

                    if (found != null) {
                        found.displayDetails();
                    } else {
                        System.out.println("Student not found!");
                    }
                    break;

                case 4:
                    // Update student
                    System.out.print("Enter Student ID: ");
                    id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter New Name: ");
                    name = sc.nextLine();

                    System.out.print("Enter New Age: ");
                    age = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter New Course: ");
                    course = sc.nextLine();

                    System.out.print("Enter New Marks: ");
                    marks = sc.nextDouble();
                    sc.nextLine();

                    if (age <= 0 || marks < 0 ||
                        marks > 100 ||
                        name.trim().isEmpty() ||
                        course.trim().isEmpty()) {

                        System.out.println("Invalid student details!");
                        break;
                    }

                    system.updateStudent(
                            id, name, age, course, marks);
                    break;

                case 5:
                    // Delete student
                    System.out.print("Enter Student ID: ");
                    id = sc.nextInt();
                    sc.nextLine();

                    system.deleteStudent(id);
                    break;

                case 6:
                    // Exit application
                    System.out.println("Thank you for using the application!");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 6);

        // Close scanner
        sc.close();
    }
}

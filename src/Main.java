import java.util.List;
import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final StudentDAO studentDAO = new StudentDAO();

    public static void main(String[] args) {
        System.out.println("=== Student Management System ===");
        studentDAO.createStudentTableIfNeeded();

        while (true) {
            printMenu();
            int choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    viewAllStudents();
                    break;
                case 3:
                    searchStudentById();
                    break;
                case 4:
                    updateStudentMarks();
                    break;
                case 5:
                    deleteStudent();
                    break;
                case 6:
                    exitProgram();
                    return;
                default:
                    System.out.println("Invalid choice. Please select a number from 1 to 6.");
            }
        }
    }

    private static void printMenu() {
        System.out.println("\nMenu:");
        System.out.println("1. Add Student");
        System.out.println("2. View All Students");
        System.out.println("3. Search Student by ID");
        System.out.println("4. Update Student Marks");
        System.out.println("5. Delete Student");
        System.out.println("6. Exit Program");
    }

    private static int readInt(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid integer.");
            }
        }
    }

    private static String readString(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    private static void addStudent() {
        System.out.println("\nEnter new student details:");
        String name = readString("Name: ");
        String course = readString("Course: ");
        int marks = readInt("Marks: ");
        int attendance = readInt("Attendance: ");

        Student student = new Student(name, course, marks, attendance);
        boolean success = studentDAO.addStudent(student);
        if (success) {
            System.out.println("Student added successfully.");
        } else {
            System.out.println("Failed to add student.");
        }
    }

    private static void viewAllStudents() {
        List<Student> students = studentDAO.getAllStudents();
        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }
        System.out.println("\nAll students:");
        for (Student student : students) {
            System.out.println(student);
        }
    }

    private static void searchStudentById() {
        int id = readInt("Enter student ID to search: ");
        Student student = studentDAO.getStudentById(id);
        if (student != null) {
            System.out.println("Student details:");
            System.out.println(student);
        } else {
            System.out.println("Student not found with ID: " + id);
        }
    }

    private static void updateStudentMarks() {
        int id = readInt("Enter student ID to update marks: ");
        int newMarks = readInt("Enter new marks: ");
        boolean updated = studentDAO.updateStudentMarks(id, newMarks);
        if (updated) {
            System.out.println("Marks updated successfully.");
        } else {
            System.out.println("Failed to update marks or student not found.");
        }
    }

    private static void deleteStudent() {
        int id = readInt("Enter student ID to delete: ");
        boolean deleted = studentDAO.deleteStudent(id);
        if (deleted) {
            System.out.println("Student deleted successfully.");
        } else {
            System.out.println("Failed to delete student or student not found.");
        }
    }

    private static void exitProgram() {
        System.out.println("Exiting program. Goodbye!");
        scanner.close();
    }
}

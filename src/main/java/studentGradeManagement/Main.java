package studentGradeManagement;

import java.io.FileNotFoundException;
import java.util.Scanner;


public class Main {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner scanner = new Scanner(System.in);
        GradeManager manager = new GradeManager();

        while (true) {
            displayMenu();
            System.out.print("Enter your choice (1-6): ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            switch (choice) {
                case 1:
                    addStudent(scanner, manager);
                    break;
                case 2:
                    manager.displayStudents();
                    break;
                case 3:
                    searchStudent(scanner, manager);
                    break;
                case 4:
                    System.out.println("\nTotal students: " + manager.getStudentCount());
                    break;
                case 5:
                    showInstructions();
                    break;
                case 6:
                    System.out.println("Thank you for using Student Grade Manager!");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }

            System.out.println("\nPress Enter to continue...");
            scanner.nextLine();
        }
    }

    private static void displayMenu() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("STUDENT GRADE MANAGEMENT SYSTEM");
        System.out.println("=".repeat(50));
        System.out.println("1. Add New Student");
        System.out.println("2. Display All Students");
        System.out.println("3. Search Student by ID");
        System.out.println("4. Show Student Count");
        System.out.println("5. View Instructions");
        System.out.println("6. Exit");
        System.out.println("=".repeat(50));
    }

    private static void addStudent(Scanner scanner, GradeManager manager) throws FileNotFoundException {
        System.out.println("\n--- Add New Student ---");

        System.out.print("Enter Student ID: ");
        String id = scanner.nextLine();

        System.out.print("Enter Student Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter Course: ");
        String course = scanner.nextLine();

        System.out.print("How many grades? (1-5): ");
        int numGrades = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        double[] grades = new double[numGrades];
        for (int i = 0; i < numGrades; i++) {
            System.out.printf("Enter grade %d (0-100): ", i + 1);
            grades[i] = scanner.nextDouble();
            scanner.nextLine(); // Consume newline
        }

        Student student = new Student(id, course, grades);
        manager.addStudent(student);
        System.out.println("Student added successfully!");
    }

    private static void searchStudent(Scanner scanner, GradeManager manager) {
        System.out.print("\nEnter Student ID to search: ");
        String id = scanner.nextLine();

        Student student = manager.findStudent(id);
        if (student != null) {
            System.out.println("\nStudent Found:");
            System.out.println(student);

            // Show individual grades
            System.out.print("Grades: ");
            double[] grades = student.getGrades();
            for (int i = 0; i < grades.length; i++) {
                System.out.printf("Grade %d: %.2f  ", i + 1, grades[i]);
            }
            System.out.println();
        } else {
            System.out.println("Student with ID " + id + " not found!");
        }
    }

    private static void showInstructions() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("INSTRUCTIONS");
        System.out.println("=".repeat(50));
        System.out.println("1. Add Student: Enter ID, name, course, and grades");
        System.out.println("2. Data is automatically saved to 'data/students.txt'");
        System.out.println("3. Grades are stored as numbers (0-100)");
        System.out.println("4. Grading Scale:");
        System.out.println("   A: 90-100, B: 80-89, C: 70-79, D: 60-69, F: 0-59");
        System.out.println("=".repeat(50));
    }
}


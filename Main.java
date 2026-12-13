import java.util.Scanner;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class Main {

    static Scanner scanner = new Scanner(System.in);
    static String fileName = "students.txt";

    public static void main(String[] args) {

        String prompt = """
                Choose one option:
                1. Show all students
                2. Add a student
                3. Delete a student
                4. Exit
                """;

        while (true) {

            System.out.println(prompt);
            int num = scanner.nextInt();
            scanner.nextLine();

            if (num < 1 || num > 4) {
                System.out.println("Invalid option.");
                continue;
            }

            if (num == 1) {
                showAllStudents();

            } else if (num == 2) {
                addStudent();

            } else if (num == 3) {
                deleteStudent();

            } else {
                System.out.println("Exit...");
                break;
            }
        }

        scanner.close();
    }

    // Show all student records
    private static void showAllStudents() {

        try {
            File file = new File(fileName);

            if (!file.exists()) {
                System.out.println("No student records found.");
                return;
            }

            Scanner reader = new Scanner(file);

            System.out.println("Student Records:");

            while (reader.hasNextLine()) {
                System.out.println(reader.nextLine());
            }

            reader.close();

        } catch (IOException e) {
            System.out.println("Error reading file.");
        }
    }

    // Add a new student
    private static void addStudent() {

        System.out.print("Enter student ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Enter student name: ");
        String name = scanner.nextLine();

        System.out.print("Enter student score: ");
        int score = scanner.nextInt();
        scanner.nextLine();

        Student student = new Student(id, name, score);

        try {
            FileWriter writer = new FileWriter(fileName, true);

            writer.write(student.toString() + "\n");
            writer.close();

            System.out.println("Student added successfully.");

        } catch (IOException e) {
            System.out.println("Error writing to file.");
        }
    }

    // Delete a student by ID
    private static void deleteStudent() {

        System.out.print("Enter student ID to delete: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        ArrayList<String> records = new ArrayList<>();
        boolean found = false;

        try {
            File file = new File(fileName);

            if (!file.exists()) {
                System.out.println("No student records found.");
                return;
            }

            Scanner reader = new Scanner(file);

            while (reader.hasNextLine()) {

                String line = reader.nextLine();
                String[] data = line.split(",");

                if (data[0].equals(String.valueOf(id))) {
                    found = true;
                } else {
                    records.add(line);
                }
            }

            reader.close();

            if (found) {

                FileWriter writer = new FileWriter(fileName);

                for (String record : records) {
                    writer.write(record + "\n");
                }

                writer.close();

                System.out.println("Student deleted successfully.");

            } else {
                System.out.println("Student not found.");
            }

        } catch (IOException e) {
            System.out.println("Error processing file.");
        }
    }
}

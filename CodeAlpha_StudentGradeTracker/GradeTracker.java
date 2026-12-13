import java.util.ArrayList;
import java.util.Scanner;
import java.io.*;
public class GradeTracker {
    static ArrayList<Student> students = new ArrayList<>();
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        loadStudents();
        int choice;
        do {
           System.out.println("===== STUDENT GRADE TRACKER =====");
            System.out.println("1. Add Student");
            System.out.println("2. Display All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Average Marks");
            System.out.println("6. Highest Marks");
            System.out.println("7. Lowest Marks");
            System.out.println("8. Exit");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    displayStudent();
                    break;
                case 3:
                    searchStudent();
                    break;
                case 4:
                    deleteStudent();
                    break;
                case 5:
                    calculateAverageMarks();
                    break;
                case 6:
                    findHighestMarks();
                    break;
                case 7:
                    findLowestMarks();
                    break;
                case 8:
                    System.out.println("Thank you for using Student Grade Tracker!");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 8);
    }


static void addStudent()
{
    System.out.print("Enter Student ID: ");
    int id = scanner.nextInt();
    scanner.nextLine(); // Consume newline
    System.out.print("Enter Student Name: ");
    String name = scanner.nextLine();
    System.out.print("Enter Marks: ");
    double marks = scanner.nextDouble();
    scanner.nextLine(); // Consume newline

    if (marks < 0 || marks > 100) {
        System.out.println("Invalid marks. Please enter a value between 0 and 100.");
        return;
    }
    Student student = new Student(id, name, marks);
    students.add(student);
    saveStudents();
    System.out.println("Student added successfully!");
}

    static void displayStudent()
    {
        if (students.isEmpty()){
            System.out.println("No students to display.");
            return;
        }
        for (Student student : students) {
            student.displayStudentInfo();
        }
    }

    static void searchStudent() {
        System.out.print("Enter Student ID to search: ");
        int id = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        boolean found = false;
        for (Student student : students) {
            if (student.id == id) {
                student.displayStudentInfo();
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("Student with ID " + id + " not found.");
        }
    }

    static void deleteStudent()
    {
        System.out.print("Enter Student ID to delete: ");
        int id = scanner.nextInt();
        
        boolean removed= students.removeIf(student -> student.id == id);
        if (removed) {
            saveStudents();
            System.out.println("Student with ID " + id + " deleted successfully.");
        } else {
            System.out.println("Student with ID " + id + " not found.");
        }
    }

    static void calculateAverageMarks() {
        if (students.isEmpty()) {
            System.out.println("No students to calculate average marks.");
            return;
        }
        double totalMarks = 0;
        for (Student student : students) {
            totalMarks += student.marks;
        }
        double averageMarks = totalMarks / students.size();
        System.out.printf("Average Marks: %.2f%n", averageMarks);
    }

    static void findHighestMarks() {
        if (students.isEmpty()) {
            System.out.println("No students to find highest marks.");
            return;
        }
        Student highestStudent = students.get(0);
        for (Student student : students) {
            if (student.marks > highestStudent.marks) {
                highestStudent = student;
            }
        }
        System.out.println("Student with Highest Marks:");
        highestStudent.displayStudentInfo();
    }

    static void findLowestMarks() {
        if (students.isEmpty()) {
            System.out.println("No students to find lowest marks.");
            return;
        }
        Student lowestStudent = students.get(0);
        for (Student student : students) {
            if (student.marks < lowestStudent.marks) {
                lowestStudent = student;
            }
        }
        System.out.println("Student with Lowest Marks:");
        lowestStudent.displayStudentInfo();
    }

    static void saveStudents(){
        try {
            FileWriter writer = new FileWriter("students.txt");

            for(Student s : students) {
                writer.write(
                    s.id + "," +
                    s.name + "," +
                    s.marks + '\n'
                );
            }

            writer.close();

            System.out.println("Student Data save Successfully!");
        }catch (IOException e) {
            System.out.println("Error saving Data!");
        }
    }

    static void loadStudents()
    {
        try{
            File file = new File("students.txt");

            if (!file.exists()){
                return;
            }

            BufferedReader reader = new BufferedReader(new FileReader(file));

            String line;

            while ((line = reader.readLine()) != null) {
                String[] data = line.split(",");

                int id = Integer .parseInt(data[0]);
                String name = data[1];
                double marks = Double.parseDouble(data[2]);

                students.add(new Student(id, name, marks));
            }

            reader.close();

            System.out.println("Student Data loaded Successfully!");
        } catch (IOException e)
        {
            System.out.println("Error Loading Data!");
        }catch (NumberFormatException e)
        {
            System.out.println("Invalid Student Data");
        }
    }
}
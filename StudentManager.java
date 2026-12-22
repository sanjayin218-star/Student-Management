import java.io.*;
import java.util.*;

public class StudentManager implements StudentOperations {

    private ArrayList<Student> students = new ArrayList<>();

    private final String FILE_NAME = "students.txt";

    @Override
    public void enrolStudent(Student student) {

        for (Student s : students) {
            if (s.getId() == student.getId()) {
                System.out.println("Student ID already exists!");
                return;
            }
        }

        students.add(student);
        System.out.println("Student enrolled successfully!");
        saveData();
    }

    @Override
    public void assignGrade(int id, String grade) {

        for (Student s : students) {
            if (s.getId() == id) {
                s.setGrade(grade);
                System.out.println("Grade updated successfully!");
                saveData();
                return;
            }
        }

        System.out.println("Student not found!");
    }

    @Override
    public void searchStudent(int id) {

        for (Student s : students) {
            if (s.getId() == id) {
                System.out.println(s);
                return;
            }
        }

        System.out.println("Student not found!");
    }

    @Override
    public void generateReport() {

        if (students.isEmpty()) {
            System.out.println("No student records available.");
            return;
        }

        System.out.println("\n===== STUDENT REPORT =====");

        for (Student s : students) {
            System.out.println(s);
        }
    }

    @Override
    public void saveData() {

        try (BufferedWriter writer =
                new BufferedWriter(new FileWriter(FILE_NAME))) {

            for (Student s : students) {
                writer.write(s.toFileString());
                writer.newLine();
            }

        } catch (IOException e) {
            System.out.println("Error saving data: " + e.getMessage());
        }
    }

    @Override
    public void loadData() {

        File file = new File(FILE_NAME);

        if (!file.exists()) {
            return;
        }

        try (BufferedReader reader =
                new BufferedReader(new FileReader(file))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split(",", -1);

                if (data.length == 4) {
                    int id = Integer.parseInt(data[0]);

                    Student student = new Student(
                        id, data[1], data[2], data[3]
                    );

                    students.add(student);
                }
            }

        } catch (IOException | NumberFormatException e) {
            System.out.println("Error loading data: " + e.getMessage());
        }
    }
}

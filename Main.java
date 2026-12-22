import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        StudentManager manager = new StudentManager();

        manager.loadData();

        int choice;

        do {
            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Enrol Student");
            System.out.println("2. Assign Grade");
            System.out.println("3. Search Student");
            System.out.println("4. Generate Student Report");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");

            try {
                choice = Integer.parseInt(sc.nextLine());

                switch (choice) {

                    case 1:
                        System.out.print("Enter Student ID: ");
                        int id = Integer.parseInt(sc.nextLine());

                        System.out.print("Enter Student Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter Course: ");
                        String course = sc.nextLine();

                        Student student =
                            new Student(id, name, course, "Not Assigned");

                        manager.enrolStudent(student);
                        break;

                    case 2:
                        System.out.print("Enter Student ID: ");
                        int gradeId = Integer.parseInt(sc.nextLine());

                        System.out.print("Enter Grade: ");
                        String grade = sc.nextLine();

                        manager.assignGrade(gradeId, grade);
                        break;

                    case 3:
                        System.out.print("Enter Student ID: ");
                        int searchId = Integer.parseInt(sc.nextLine());

                        manager.searchStudent(searchId);
                        break;

                    case 4:
                        manager.generateReport();
                        break;

                    case 5:
                        manager.saveData();
                        System.out.println("Thank you for using the system!");
                        break;

                    default:
                        System.out.println("Invalid choice!");
                }

            } catch (NumberFormatException e) {
                choice = 0;
                System.out.println("Please enter a valid number!");
            }

        } while (choice != 5);

        sc.close();
    }
}

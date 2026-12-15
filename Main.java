import java.io.IOException;
import java.util.Scanner;

/**
 * Console menus. All keyboard input is read here, using ONE Scanner and nextLine().
 */
public class Main {

    private static final Scanner scanner = new Scanner(System.in);
    private static AttendanceService service;

    public static void main(String[] args) {
        try {
            service = new AttendanceService(new FileManager("data"));
        } catch (IOException e) {
            System.out.println("Cannot start: " + e.getMessage());
            System.out.println("Please correct the file in the data folder and run again.");
            return;
        }

        boolean running = true;
        while (running) {
            System.out.println();
            System.out.println("MAIN MENU");
            System.out.println("1. Teacher menu");
            System.out.println("2. Student menu");
            System.out.println("0. Exit");
            int choice = readInt("Enter choice: ", 0, 2);

            switch (choice) {
                case 1 -> showTeacherMenu();
                case 2 -> showStudentMenu();
                default -> {
                    System.out.println("Goodbye!");
                    running = false;
                }
            }
        }
    }

    // ------------------------------------------------------------ teacher

    private static void showTeacherMenu() {
        User teacher = new Teacher();       // polymorphism: a User variable holds a Teacher
        teacher.showProfile();

        boolean back = false;
        while (!back) {
            System.out.println();
            System.out.println("TEACHER MENU");
            System.out.println("1. Register student");
            System.out.println("2. View students");
            System.out.println("3. Mark or correct attendance");
            System.out.println("4. View all attendance");
            System.out.println("5. View reports");
            System.out.println("0. Back");
            int choice = readInt("Enter choice: ", 0, 5);

            switch (choice) {
                case 1 -> registerStudent();
                case 2 -> service.showStudents();
                case 3 -> markAttendance();
                case 4 -> service.showAllAttendance();
                case 5 -> showReports();
                default -> back = true;
            }
        }
    }

    private static void registerStudent() {
        String name = readRequired("Student name: ");
        String roll = readRequired("Roll number: ");
        String department = readRequired("Department: ");
        try {
            Student s = service.registerStudent(name, roll, department);
            System.out.println("Student " + s.getId() + " saved. Attendance: "
                    + java.util.Arrays.toString(s.getAttendance()));
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (IOException e) {
            System.out.println("Could not save the file: " + e.getMessage());
        }
    }

    private static void markAttendance() {
        if (service.isEmpty()) {
            System.out.println("No records found.");
            return;
        }
        service.showStudents();

        Student student = null;
        while (student == null) {
            int id = readInt("Enter student ID (0 to cancel): ", 0, Integer.MAX_VALUE);
            if (id == 0) {
                return;
            }
            student = service.findStudent(id);
            if (student == null) {
                System.out.println("Student ID not found.");
            }
        }

        System.out.println("ATTENDANCE ENTRY for " + student.getName());
        int day = readInt("Day number from 1 to 5: ", 1, 5);
        int status = readInt("Status: 1 Present or 2 Absent: ", 1, 2);
        try {
            service.markAttendance(student.getId(), day, status);
            System.out.println("Attendance saved.");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (IOException e) {
            System.out.println("Could not save the file: " + e.getMessage());
        }
    }

    private static void showReports() {
        service.showReport();
        int save = readInt("Save report? 1 Yes, 0 No: ", 0, 1);
        if (save == 1) {
            try {
                service.saveReport();
            } catch (IOException e) {
                System.out.println("Could not save the report: " + e.getMessage());
            }
        }
    }

    // ------------------------------------------------------------ student

    private static void showStudentMenu() {
        if (service.isEmpty()) {
            System.out.println("No records found.");
            return;
        }
        Student student = null;
        while (student == null) {
            int id = readInt("Enter student ID (0 to go back): ", 0, Integer.MAX_VALUE);
            if (id == 0) {
                return;
            }
            student = service.findStudent(id);
            if (student == null) {
                System.out.println("Student ID not found.");
            }
        }

        boolean back = false;
        while (!back) {
            System.out.println();
            System.out.println("STUDENT MENU");
            System.out.println("1. View my profile");
            System.out.println("2. View my attendance");
            System.out.println("0. Back");
            int choice = readInt("Enter choice: ", 0, 2);

            switch (choice) {
                case 1 -> {
                    User user = student;        // polymorphism: calls Student's showProfile()
                    user.showProfile();
                }
                case 2 -> service.showAttendance(student);
                default -> back = true;
            }
        }
    }

    // ------------------------------------------------------------ input helpers

    /** Keeps asking until the user types a whole number between min and max. */
    private static int readInt(String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.hasNextLine() ? scanner.nextLine().trim() : "0";
            try {
                int value = Integer.parseInt(line);
                if (value >= min && value <= max) {
                    return value;
                }
            } catch (NumberFormatException e) {
                // fall through to the error message
            }
            System.out.println("Invalid input. Enter a number from " + min
                    + (max == Integer.MAX_VALUE ? " upwards." : " to " + max + "."));
        }
    }

    /** Keeps asking until the user types something that is not blank. */
    private static String readRequired(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.hasNextLine() ? scanner.nextLine().trim() : "";
            if (!line.isEmpty()) {
                return line;
            }
            System.out.println("This field is required.");
        }
    }
}

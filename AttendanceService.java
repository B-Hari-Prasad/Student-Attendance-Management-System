import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;

/**
 * Project actions: register students, mark attendance, show attendance and reports.
 * Composition: this class owns the student list and the roll-number set.
 */
public class AttendanceService {

    private final FileManager fileManager;
    private final ArrayList<Student> students = new ArrayList<>();
    private final HashSet<String> rollNumbers = new HashSet<>();
    private int nextId = 1;

    /** Loads saved data. Throws IOException (with file and line) if a record is invalid. */
    public AttendanceService(FileManager fileManager) throws IOException {
        this.fileManager = fileManager;
        List<Student> loaded = fileManager.loadStudents();      // all-or-nothing
        int maxId = 0;
        for (Student s : loaded) {
            students.add(s);
            rollNumbers.add(s.getRollNumber());                 // rebuild the HashSet
            maxId = Math.max(maxId, s.getId());
        }
        nextId = maxId + 1;                                     // empty list -> starts at 1
    }

    // ---------------------------------------------------------- Module 1

    public Student registerStudent(String name, String rollNumber, String department) throws IOException {
        name = name.trim();
        department = department.trim();
        String key = rollNumber.trim().toUpperCase(Locale.ROOT);

        if (name.isEmpty() || key.isEmpty() || department.isEmpty()) {
            throw new IllegalArgumentException("Name, roll number and department are required");
        }
        if (hasBadCharacters(name) || hasBadCharacters(key) || hasBadCharacters(department)) {
            throw new IllegalArgumentException("Text cannot contain | or line breaks");
        }
        if (rollNumbers.contains(key)) {
            throw new IllegalArgumentException("Roll number already exists");
        }

        Student student = new Student(nextId, name, key, department);

        // Save first. Memory changes only after the file is written successfully.
        List<Student> copy = new ArrayList<>(students);
        copy.add(student);
        fileManager.saveStudents(copy);

        students.add(student);
        rollNumbers.add(key);
        nextId++;
        return student;
    }

    private boolean hasBadCharacters(String text) {
        return text.contains("|") || text.contains("\n") || text.contains("\r");
    }

    public Student findStudent(int id) {
        for (Student s : students) {
            if (s.getId() == id) {
                return s;
            }
        }
        return null;
    }

    public boolean isEmpty() {
        return students.isEmpty();
    }

    public void showStudents() {
        if (students.isEmpty()) {
            System.out.println("No records found.");
            return;
        }
        System.out.printf("%-4s %-22s %-10s %-12s%n", "ID", "Name", "Roll No", "Department");
        for (Student s : students) {
            System.out.printf("%-4d %-22s %-10s %-12s%n",
                    s.getId(), s.getName(), s.getRollNumber(), s.getDepartment());
        }
    }

    // ---------------------------------------------------------- Module 2

    /** Marks or corrects one day. Only that day's value changes; undone if saving fails. */
    public void markAttendance(int studentId, int dayNumber, int status) throws IOException {
        Student student = findStudent(studentId);
        if (student == null) {
            throw new IllegalArgumentException("Student ID not found");
        }
        int[] oldAttendance = student.getAttendance();   // a copy, kept in case saving fails
        student.markDay(dayNumber, status);              // validates; throws before changing anything
        try {
            fileManager.saveStudents(students);
        } catch (IOException e) {
            // cancel the change in memory: put back a record with the old values
            int index = students.indexOf(student);
            students.set(index, new Student(student.getId(), student.getName(),
                    student.getRollNumber(), student.getDepartment(), oldAttendance));
            throw e;
        }
    }

    // ---------------------------------------------------------- Module 3

    public void showAttendance(Student s) {
        int[] a = s.getAttendance();
        StringBuilder line = new StringBuilder();
        for (int i = 0; i < Student.DAYS_IN_WEEK; i++) {
            if (i > 0) {
                line.append(i == 3 ? "\n" : " | ");   // 3 days on line one, 2 on line two
            }
            line.append(Student.getDayName(i)).append(' ').append(Student.statusText(a[i]));
        }
        System.out.println(line);
        System.out.println("Present: " + s.countPresent() + " | Absent: " + s.countAbsent()
                + " | Not marked: " + s.countUnmarked());
        if (s.countMarked() == 0) {
            System.out.println("Attendance not marked");
        } else {
            System.out.printf(Locale.ROOT, "Attendance percentage: %.2f%%%n", s.getPercentage());
        }
    }

    public void showAllAttendance() {
        if (students.isEmpty()) {
            System.out.println("No records found.");
            return;
        }
        for (Student s : students) {
            System.out.println("--- ID " + s.getId() + " | " + s.getName() + " | " + s.getRollNumber() + " ---");
            showAttendance(s);
            System.out.println();
        }
    }

    // ---------------------------------------------------------- Module 4

    public List<String> buildReport() {
        int present = 0, absent = 0, unmarked = 0;
        for (Student s : students) {
            present += s.countPresent();
            absent += s.countAbsent();
            unmarked += s.countUnmarked();
        }
        List<String> lines = new ArrayList<>();
        lines.add("CLASS ATTENDANCE REPORT (one teaching week)");
        lines.add("Students: " + students.size());
        lines.add("Total present entries: " + present);
        lines.add("Total absent entries: " + absent);
        lines.add("Total not marked entries: " + unmarked);
        for (Student s : students) {
            String pct = s.countMarked() == 0
                    ? "Attendance not marked"
                    : String.format(Locale.ROOT, "%.2f%%", s.getPercentage());
            lines.add(s.getId() + " | " + s.getName() + " | " + s.getRollNumber()
                    + " | Present: " + s.countPresent()
                    + " | Absent: " + s.countAbsent()
                    + " | Not marked: " + s.countUnmarked()
                    + " | " + pct);
        }
        return lines;
    }

    public void showReport() {
        for (String line : buildReport()) {
            System.out.println(line);
        }
    }

    public void saveReport() throws IOException {
        fileManager.saveReport(buildReport());
        System.out.println("Report saved to " + fileManager.getReportFile());
    }
}

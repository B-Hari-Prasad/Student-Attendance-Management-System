import java.util.Arrays;

/**
 * A student with a five-day attendance array.
 * Attendance values: 0 = not marked, 1 = present, 2 = absent.
 * Index 0 = Monday ... index 4 = Friday.
 */
public class Student extends User {

    public static final int DAYS_IN_WEEK = 5;
    private static final String[] DAY_NAMES = {
            "Monday", "Tuesday", "Wednesday", "Thursday", "Friday"
    };

    private final String rollNumber;
    private final String department;
    private final int[] attendance;      // composition: the student owns its array

    public Student(int id, String name, String rollNumber, String department, int[] attendance) {
        super(id, name);
        if (attendance == null || attendance.length != DAYS_IN_WEEK) {
            throw new IllegalArgumentException("Attendance must have exactly 5 values");
        }
        for (int value : attendance) {
            if (value < 0 || value > 2) {
                throw new IllegalArgumentException("Attendance values must be 0, 1 or 2");
            }
        }
        this.rollNumber = rollNumber;
        this.department = department;
        this.attendance = attendance.clone();   // copy so outside code cannot change it
    }

    /** Creates a new student with all five days "not marked". */
    public Student(int id, String name, String rollNumber, String department) {
        this(id, name, rollNumber, department, new int[DAYS_IN_WEEK]);
    }

    public String getRollNumber() {
        return rollNumber;
    }

    public String getDepartment() {
        return department;
    }

    /** Returns a copy, so the caller cannot modify the record by accident. */
    public int[] getAttendance() {
        return attendance.clone();
    }

    public static String getDayName(int index) {
        return DAY_NAMES[index];
    }

    public static String statusText(int value) {
        if (value == 1) return "Present";
        if (value == 2) return "Absent";
        return "Not marked";
    }

    /**
     * Sets one day. dayNumber is 1..5 (shown to the user), status is 1 or 2.
     * The whole change is validated first; the array is untouched when input is bad.
     */
    public void markDay(int dayNumber, int status) {
        if (dayNumber < 1 || dayNumber > DAYS_IN_WEEK) {
            throw new IllegalArgumentException("Day number must be from 1 to 5");
        }
        if (status != 1 && status != 2) {
            throw new IllegalArgumentException("Status must be 1 (Present) or 2 (Absent)");
        }
        attendance[dayNumber - 1] = status;     // day 1 is index 0
    }

    // ---------- attendance calculation (Module 3) ----------

    public int countPresent() {
        int present = 0;
        for (int value : attendance) {
            if (value == 1) present++;
        }
        return present;
    }

    public int countAbsent() {
        int absent = 0;
        for (int value : attendance) {
            if (value == 2) absent++;
        }
        return absent;
    }

    public int countMarked() {
        return countPresent() + countAbsent();
    }

    public int countUnmarked() {
        return DAYS_IN_WEEK - countMarked();
    }

    /** Percentage over marked days only. Call only when countMarked() > 0. */
    public double getPercentage() {
        return countPresent() * 100.0 / countMarked();
    }

    @Override
    public void showProfile() {
        System.out.println("Role       : Student");
        System.out.println("ID         : " + getId());
        System.out.println("Name       : " + getName());
        System.out.println("Roll number: " + rollNumber);
        System.out.println("Department : " + department);
        System.out.println("Attendance : " + Arrays.toString(attendance));
    }
}

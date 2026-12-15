import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/**
 * Reads and writes the project text files (UTF-8).
 * students.txt line format: id|name|rollNumber|department|1,1,2,0,0
 */
public class FileManager {

    private final Path dataFolder;
    private final Path studentsFile;
    private final Path reportFile;

    public FileManager(String folderName) {
        this.dataFolder = Paths.get(folderName);
        this.studentsFile = dataFolder.resolve("students.txt");
        this.reportFile = dataFolder.resolve("report.txt");
    }

    public Path getReportFile() {
        return reportFile;
    }

    // ---------------------------------------------------------------- load

    /**
     * Loads students into a temporary list and returns it only when every line is valid.
     * On a bad line an IOException names the file and line number; the file is left untouched.
     */
    public List<Student> loadStudents() throws IOException {
        Files.createDirectories(dataFolder);
        List<Student> temp = new ArrayList<>();
        if (!Files.exists(studentsFile)) {
            return temp;                            // first run: empty list
        }

        Set<Integer> ids = new HashSet<>();
        Set<String> rolls = new HashSet<>();

        try (BufferedReader reader = Files.newBufferedReader(studentsFile, StandardCharsets.UTF_8)) {
            String line;
            int lineNo = 0;
            while ((line = reader.readLine()) != null) {
                lineNo++;
                if (line.isBlank()) {
                    continue;
                }
                String[] fields = line.split("\\|", -1);     // -1 keeps an empty last field
                if (fields.length != 5) {
                    throw bad(lineNo, "expected 5 fields but found " + fields.length);
                }

                int id;
                try {
                    id = Integer.parseInt(fields[0].trim());
                } catch (NumberFormatException e) {
                    throw bad(lineNo, "ID is not a number");
                }
                if (id <= 0) {
                    throw bad(lineNo, "ID must be positive");
                }
                if (!ids.add(id)) {
                    throw bad(lineNo, "duplicate ID " + id);
                }

                String name = fields[1].trim();
                String roll = fields[2].trim().toUpperCase(Locale.ROOT);
                String department = fields[3].trim();
                if (name.isEmpty() || roll.isEmpty() || department.isEmpty()) {
                    throw bad(lineNo, "name, roll number and department cannot be blank");
                }
                if (!rolls.add(roll)) {
                    throw bad(lineNo, "duplicate roll number " + roll);
                }

                String[] parts = fields[4].split(",", -1);
                if (parts.length != Student.DAYS_IN_WEEK) {
                    throw bad(lineNo, "attendance must have exactly 5 values but found " + parts.length);
                }
                int[] attendance = new int[Student.DAYS_IN_WEEK];
                for (int i = 0; i < parts.length; i++) {
                    try {
                        attendance[i] = Integer.parseInt(parts[i].trim());
                    } catch (NumberFormatException e) {
                        throw bad(lineNo, "attendance value '" + parts[i] + "' is not a number");
                    }
                    if (attendance[i] < 0 || attendance[i] > 2) {
                        throw bad(lineNo, "attendance values must be 0, 1 or 2");
                    }
                }
                temp.add(new Student(id, name, roll, department, attendance));
            }
        }
        return temp;
    }

    private IOException bad(int lineNo, String message) {
        return new IOException(studentsFile.getFileName() + " line " + lineNo + ": " + message);
    }

    // ---------------------------------------------------------------- save

    public void saveStudents(List<Student> students) throws IOException {
        List<String> lines = new ArrayList<>();
        for (Student s : students) {
            int[] a = s.getAttendance();
            lines.add(s.getId() + "|" + s.getName() + "|" + s.getRollNumber() + "|"
                    + s.getDepartment() + "|"
                    + a[0] + "," + a[1] + "," + a[2] + "," + a[3] + "," + a[4]);
        }
        writeSafely(studentsFile, lines);
    }

    public void saveReport(List<String> reportLines) throws IOException {
        writeSafely(reportFile, reportLines);
    }

    /** Writes to a temporary file first, closes it, then replaces the original. */
    private void writeSafely(Path target, List<String> lines) throws IOException {
        Files.createDirectories(dataFolder);
        Path temp = dataFolder.resolve(target.getFileName() + ".tmp");
        try (BufferedWriter writer = Files.newBufferedWriter(temp, StandardCharsets.UTF_8)) {
            for (String line : lines) {
                writer.write(line);
                writer.newLine();
            }
        }
        Files.move(temp, target, StandardCopyOption.REPLACE_EXISTING);
    }
}

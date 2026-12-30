# Student Attendance Management System

A console-based standalone Java application developed to record student attendance for one five-day teaching week. This project demonstrates the practical implementation of Core Java concepts and Object-Oriented Programming principles.

## Project Overview

The Student Attendance Management System allows a teacher to register students and mark attendance for each day from Monday to Friday through a menu-driven console interface.

Every day has three separate states: Present, Absent and Not marked yet. An unfinished week therefore never produces misleading totals, because unmarked days are not counted as absences.

Students can view their own profile, five-day attendance and attendance percentage.

## Technologies Used

- **Programming Language:** Java
- **Java Version:** Java 21
- **Application Type:** Console-Based Standalone Application
- **IDE:** IntelliJ IDEA / Eclipse
- **Build Tool:** Not Applicable
- **Data Storage:** Text files (`students.txt`, `report.txt`)

## Concepts Covered

- Java Fundamentals
- Object-Oriented Programming
- Classes and Objects
- Encapsulation
- Inheritance
- Abstraction
- Polymorphism
- Composition
- Constructors
- Methods
- Conditional Statements
- Loops
- Arrays (`int[5]` for five-day attendance)
- Collections Framework (`ArrayList`, `HashSet`)
- File Handling (`BufferedReader`, `BufferedWriter`)
- Exception Handling

## Features

1. Register a new student with a unique roll number.
2. View all students.
3. Mark or correct attendance for any day (Monday to Friday).
4. View all attendance records with percentage.
5. View the class report and save it to `report.txt`.
6. Student menu to view own profile and attendance.
7. Records are saved in `students.txt` and loaded again on restart.
8. Exit the application.

## Attendance Values

| Value | Meaning |
|-------|---------|
| 0 | Not marked yet |
| 1 | Present |
| 2 | Absent |

Percentage = present days x 100 / marked days (present + absent). If no day is marked, the application shows "Attendance not marked".

## Project Structure

```text
StudentAttendanceSystem/
│
├── src/
│   ├── User.java
│   ├── Teacher.java
│   ├── Student.java
│   ├── AttendanceService.java
│   ├── FileManager.java
│   └── Main.java
│
├── data/                  (created automatically when the program runs)
│   ├── students.txt
│   └── report.txt
│
└── README.md
```

| File | Purpose |
|------|---------|
| `User.java` | Abstract parent class with id, name and abstract `showProfile()` |
| `Teacher.java` | Built-in teacher (ID 0), extends `User` |
| `Student.java` | Student with roll number, department and attendance array, extends `User` |
| `AttendanceService.java` | Registering students, marking attendance, calculations and reports |
| `FileManager.java` | Reading and writing the text files |
| `Main.java` | Console menus and keyboard input |

## Prerequisites

Make sure the following software is installed:

- Java Development Kit (JDK) 21 or above
- Any Java IDE such as IntelliJ IDEA or Eclipse
- Git (optional, for version control)

## How to Run the Project

### Option 1: Using IntelliJ IDEA

1. Create a new Java project and set the JDK to 21.
2. Copy the six `.java` files into the project's `src` folder.
3. Open `Main.java` and click the green Run button next to `main`.

### Option 2: Using the Command Line

#### Step 1: Clone the Repository

```bash
git clone https://github.com/your-username/StudentAttendanceSystem.git
```

#### Step 2: Navigate to the Project Directory

```bash
cd StudentAttendanceSystem
```

#### Step 3: Compile the Java Files

```bash
javac -d out src/*.java
```

#### Step 4: Execute the Application

```bash
java -cp out Main
```

Run the command from the project folder, so the `data` folder is created there.

## Sample Application Output

```text
MAIN MENU
1. Teacher menu
2. Student menu
0. Exit
Enter choice: 1

TEACHER MENU
1. Register student
2. View students
3. Mark or correct attendance
4. View all attendance
5. View reports
0. Back
Enter choice: 1
Student name: Ananya Rao
Roll number: CSE001
Department: CSE
Student 1 saved. Attendance: [0, 0, 0, 0, 0]

Enter choice: 3
ID   Name                   Roll No    Department
1    Ananya Rao             CSE001     CSE
Enter student ID (0 to cancel): 1
ATTENDANCE ENTRY for Ananya Rao
Day number from 1 to 5: 1
Status: 1 Present or 2 Absent: 1
Attendance saved.

Enter choice: 4
--- ID 1 | Ananya Rao | CSE001 ---
Monday Present | Tuesday Present | Wednesday Absent
Thursday Not marked | Friday Not marked
Present: 2 | Absent: 1 | Not marked: 2
Attendance percentage: 66.67%
```

## Saved Data Format

`data/students.txt` stores one student on each line:

```text
id|name|rollNumber|department|five attendance values
1|Ananya Rao|CSE001|CSE|1,1,2,0,0
2|Ravi Shah|CSE002|CSE|1,2,1,1,0
```

## Learning Outcomes

After studying and implementing this project, learners will be able to:

- Understand how to develop standalone Java applications.
- Apply Object-Oriented Programming concepts such as inheritance, abstraction and polymorphism.
- Organize Java programs using multiple classes.
- Implement menu-driven applications.
- Use arrays, `ArrayList` and `HashSet` for storing and checking data.
- Read and write text files safely.
- Handle user input and runtime exceptions.

## Future Enhancements

- Support multiple teaching weeks.
- Add passwords for teacher and student login.
- Integrate MySQL using JDBC.
- Add sorting and filtering of reports.
- Introduce a graphical user interface using Java Swing.

## Author

**Your Name**

- Roll No: ________
- GitHub: https://github.com/your-username

## License

This project is available for educational and learning purposes.

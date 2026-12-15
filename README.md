# Student Attendance Management System

A Java console application that records student attendance for one five-day teaching week (Monday to Friday).

## About the project
A class teacher needs a clear record of who attended each day. This application keeps three separate states for every day: **Present**, **Absent** and **Not marked yet**. An unfinished week therefore never produces misleading totals, because unmarked days are not counted as absences.

## Features
- Teacher can register students with a unique roll number
- Teacher can mark or correct attendance for any day (Monday to Friday)
- Students can view their own profile, five-day attendance and percentage
- Percentage is calculated only over the days that were marked
- Class report with total present, absent and unmarked entries
- Report can be saved to `report.txt`
- Data is saved to `students.txt`, so records are kept after restart
- Input validation on all menus and fields

## Java concepts used
| Concept | Where it is used |
|---|---|
| OOP | `User`, `Teacher` and `Student` show inheritance, abstraction, polymorphism, encapsulation and composition |
| Arrays | `int[5]` stores the five attendance values (0 = not marked, 1 = present, 2 = absent) |
| Collections | `ArrayList` stores students; `HashSet` prevents duplicate roll numbers |
| File handling | `BufferedReader` and `BufferedWriter` read and write text files, with safe saving through a temporary file |

## Project structure
| File | Purpose |
|---|---|
| `Main.java` | Console menus and keyboard input |
| `AttendanceService.java` | Registering, marking attendance, calculations and reports |
| `FileManager.java` | Reading and writing the text files |
| `User.java` | Abstract parent class |
| `Teacher.java` | Built-in teacher (ID 0) |
| `Student.java` | Student with roll number, department and attendance array |

## How to run
1. Install JDK 21 and open the project in IntelliJ IDEA (or any Java IDE).
2. Put the six `.java` files in the `src` folder.
3. Run `Main.java`.
4. Choose from the menus by typing the number and pressing Enter.

A `data` folder is created automatically for `students.txt` and `report.txt`.

## Sample output
```
Monday Present | Tuesday Present | Wednesday Absent
Thursday Not marked | Friday Not marked
Present: 2 | Absent: 1 | Not marked: 2
Attendance percentage: 66.67%
```

## Author
B Hari Prasad


# Task 5 – Report Card Generator

## Overview
Report Card Generator is a Java-based application that reads student names and marks from a text file, calculates total marks and percentages, assigns grades, and generates a report in a separate output file. It demonstrates file handling, input validation, and exception handling in Java.

## Features
- Reads student records from a text file.
- Processes marks for five subjects per student.
- Calculates total marks and percentages.
- Assigns grades based on predefined percentage criteria.
- Handles missing files and invalid marks.
- Generates and saves student reports in an output file.

## Technologies Used
- Java
- File Handling
- BufferedReader
- BufferedWriter

## Concepts Implemented
- **File Reading:** Reads student details and marks from `students.txt`.
- **File Writing:** Generates the final report in `report.txt`.
- **Exception Handling:** Handles missing files and invalid input.
- **Input Validation:** Checks whether marks are numeric and within the valid range.
- **Conditional Statements:** Determines grades based on percentages.

## How to Run

1. Clone the repository:

```bash
git clone https://github.com/Sarthak-797/AscentLabs_Task5
```

2. Navigate to the project folder:

```bash
cd AscentLabs_Task5
```

3. Compile the Java file:

```bash
javac ReportCardGenerator.java
```

4. Run the application:

```bash
java ReportCardGenerator
```

## Input Format

Student details should be stored in `students.txt` in the following format:

```text
Name,Mark1,Mark2,Mark3,Mark4,Mark5
```

Example:
```text
Rahul,85,90,78,88,92
Priya,92,88,95,90,96
Amit,65,70,60,75,68
Sneha,45,50,55,60,52
Rohan,75,82,80,85,78
```

## Sample Output

After executing the program, a `report.txt` file is generated automatically.
file will contain each student's total marks, percentage, and grade.

### Generated Report (report.txt)

```text
Student Name: Rahul
Total Marks: 423.0 / 500
Percentage: 84.60%
Grade: A
------------------------------------------
Student Name: Priya
Total Marks: 396.0 / 500
Percentage: 79.20%
Grade: B
------------------------------------------
Student Name: Amit
Total Marks: 347.0 / 500
Percentage: 69.40%
Grade: C
------------------------------------------
Total valid students: 3
```

## Learning Outcome
Gained practical experience in Java file handling, reading and writing text files, validating input data, and managing exceptions in real-world scenarios.

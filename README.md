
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

## Project Structure
```text
Task5/
├── ReportCardGenerator.java
├── students.txt
├── report.txt
└── README.md
```

## How to Run

Compile the Java file:
```bash
javac ReportCardGenerator.java
```

Run the application:
```bash
java ReportCardGenerator
```

## Input Format
```text
Name,Mark1,Mark2,Mark3,Mark4,Mark5
```

## Output
The application generates a `report.txt` file containing each student's total marks, percentage, and grade.

## Learning Outcome
Gained practical experience in Java file handling, reading and writing text files, validating input data, and managing exceptions in real-world scenarios.

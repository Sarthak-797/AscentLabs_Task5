import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class ReportCardGenerators {

    public static void main(String[] args) {

        String inputFile = "students.txt";
        String outputFile = "report.txt";
        File file = new File(inputFile);

        if (!file.exists()) {
            System.out.println("Error: students.txt file not found.");
            System.out.println("Please provide the input file and try again.");
            return;
        }

        int validStudents = 0;
        int invalidStudents = 0;

        try (
            BufferedReader reader = new BufferedReader(
                new FileReader(inputFile));
            BufferedWriter writer = new BufferedWriter(
                new FileWriter(outputFile))
        ) {

            writer.write("========== STUDENT REPORT CARDS ==========");
            writer.newLine();
            writer.newLine();

            String line;

            while ((line = reader.readLine()) != null) {

                if (line.trim().isEmpty()) {
                    continue;
                }

                boolean valid = processStudent(line, writer);

                if (valid) {
                    validStudents++;
                } else {
                    invalidStudents++;
                }
            }

            if (validStudents == 0 && invalidStudents == 0) {
                writer.write("No student records found.");
                writer.newLine();
            }

            writer.newLine();
            writer.write("========== REPORT SUMMARY ==========");
            writer.newLine();
            writer.write("Total valid students: " + validStudents);
            writer.newLine();
            writer.write("Total invalid students: " + invalidStudents);
            writer.newLine();

            System.out.println("Report generated successfully!");
            System.out.println("Check the report.txt file.");

        } catch (IOException e) {

            System.out.println("File error: " + e.getMessage());
        }
    }

    public static boolean processStudent(
            String line, BufferedWriter writer) throws IOException {

        try {

            String[] data = line.split(",", -1);

            if (data.length != 6 || data[0].trim().isEmpty()) {
                throw new IllegalArgumentException(
                    "Invalid record format. Expected name and 5 marks.");
            }

            String name = data[0].trim();

            double[] marks = new double[5];

            for (int i = 0; i < 5; i++) {
                marks[i] = Double.parseDouble(data[i + 1].trim());
            }

            validateMarks(marks);

            double total = 0;

            for (double mark : marks) {
                total += mark;
            }

            double percentage = total / 5;

            String grade = calculateGrade(percentage);

            writeValidStudent(
                writer, name, total, percentage, grade);

            return true;

        } catch (NumberFormatException e) {

            writeInvalidStudent(
                writer, line, "One or more marks are not numeric.");

        } catch (IllegalArgumentException e) {

            writeInvalidStudent(
                writer, line, e.getMessage());
        }

        return false;
    }

    public static void validateMarks(double[] marks) {

        for (double mark : marks) {

            if (!Double.isFinite(mark)) {
                throw new IllegalArgumentException(
                    "Marks must be finite numbers.");
            }

            if (mark < 0 || mark > 100) {
                throw new IllegalArgumentException(
                    "Marks must be between 0 and 100.");
            }
        }
    }

    public static String calculateGrade(double percentage) {

        if (percentage >= 90) {
            return "A+";
        } else if (percentage >= 80) {
            return "A";
        } else if (percentage >= 70) {
            return "B";
        } else if (percentage >= 60) {
            return "C";
        } else if (percentage >= 50) {
            return "D";
        } else {
            return "F";
        }
    }

    public static void writeValidStudent(
            BufferedWriter writer, String name,
            double total, double percentage, String grade)
            throws IOException {

        writer.write("Student Name: " + name);
        writer.newLine();

        writer.write(String.format(
            "Total Marks: %.2f / 500", total));
        writer.newLine();

        writer.write(String.format(
            "Percentage: %.2f%%", percentage));
        writer.newLine();

        writer.write("Grade: " + grade);
        writer.newLine();

        writer.write("------------------------------------------");
        writer.newLine();
    }

    public static void writeInvalidStudent(
            BufferedWriter writer, String line, String reason)
            throws IOException {

        writer.write("INVALID STUDENT RECORD !!!");
        writer.newLine();

        writer.write("Original Record: " + line);
        writer.newLine();

        writer.write("Reason: " + reason);
        writer.newLine();

        writer.write("------------------------------------------");
        writer.newLine();
    }
}

package task5;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class ReportCardGenerator {

    public static void main(String[] args) {

        String inputFile = "task5/students.txt";
        String outputFile = "report.txt";

        try (
            BufferedReader reader = new BufferedReader(
                new FileReader(inputFile));
            BufferedWriter writer = new BufferedWriter(
                new FileWriter(outputFile)
            )
        ) {

            writer.write("========== STUDENT REPORT CARDS ==========");
            writer.newLine();
            writer.newLine();

            String line;
            int validStudents = 0;

            while ((line = reader.readLine()) != null) {

                if (line.trim().isEmpty()) {
                    continue;
                }

                try {
                    String[] data = line.split(",");

                    if (data.length != 6 || data[0].trim().isEmpty()) {
                        throw new IllegalArgumentException(
                            "Invalid record format");
                    }

                    String name = data[0].trim();

                    double mark1 = Double.parseDouble(data[1].trim());
                    double mark2 = Double.parseDouble(data[2].trim());
                    double mark3 = Double.parseDouble(data[3].trim());
                    double mark4 = Double.parseDouble(data[4].trim());
                    double mark5 = Double.parseDouble(data[5].trim());
                    
                    if (mark1 < 0 || mark1 > 100 || mark2 < 0 || mark2 > 100 || mark3 < 0 || mark3 > 100 || 
                        mark4 < 0 || mark4 > 100 || mark5 < 0 || mark5 > 100) {

                        throw new IllegalArgumentException(
                            "Marks must be between 0 and 100"
                        );
                    }

                    double total = mark1 + mark2 + mark3 + mark4 + mark5;
                    double percentage = total / 5;

                    String grade;

                    if (percentage >= 90) {
                        grade = "A+";
                    } else if (percentage >= 80) {
                        grade = "A";
                    } else if (percentage >= 70) {
                        grade = "B";
                    } else if (percentage >= 60) {
                        grade = "C";
                    } else if (percentage >= 50) {
                        grade = "D";
                    } else {
                        grade = "F";
                    }

                    writer.write("Student Name: " + name);
                    writer.newLine();
                    writer.write("Total Marks: " + total + " / 500");
                    writer.newLine();
                    writer.write(String.format(
                        "Percentage: %.2f%%", percentage
                    ));
                    writer.newLine();
                    writer.write("Grade: " + grade);
                    writer.newLine();
                    writer.write("------------------------------------------");
                    writer.newLine();

                    validStudents++;

                } catch (NumberFormatException e) {
                    System.out.println(
                        "Skipping invalid marks: " + line
                    );

                } catch (IllegalArgumentException e) {
                    System.out.println(
                        "Skipping invalid record: " + line
                        + " (" + e.getMessage() + ")"
                    );
                }
            }

            writer.write("Total valid students: " + validStudents);
            writer.newLine();

            System.out.println("Report generated successfully!");
            System.out.println("Check the report.txt file.");

        } catch (IOException e) {
            System.out.println(
                "File error: " + e.getMessage()
            );
        }
    }
}

import java.util.Scanner;

public class StudentGradeCalculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double physicsMarks;
        double chemistryMarks;
        double mathsMarks;
        int numberOfSubjects = 3;

        System.out.print("Enter marks in Physics: ");
        physicsMarks = input.nextDouble();

        System.out.print("Enter marks in Chemistry: ");
        chemistryMarks = input.nextDouble();

        System.out.print("Enter marks in Maths: ");
        mathsMarks = input.nextDouble();

        double totalMarks = physicsMarks + chemistryMarks + mathsMarks;
        double averageMarks = totalMarks / numberOfSubjects;

        String grade;
        String remarks;

        if (averageMarks >= 80) {
            grade = "A";
            remarks = "Level 4, above agency-normalized standards";
        } else if (averageMarks >= 70) {
            grade = "B";
            remarks = "Level 3, at agency-normalized standards";
        } else if (averageMarks >= 60) {
            grade = "C";
            remarks = "Level 2, below, but approaching agency-normalized standards";
        } else if (averageMarks >= 50) {
            grade = "D";
            remarks = "Level 1, well below agency-normalized standards";
        } else if (averageMarks >= 40) {
            grade = "E";
            remarks = "Level 1-, too below agency-normalized standards";
        } else {
            grade = "R";
            remarks = "Remedial standards";
        }

        System.out.println("Average Mark: " + averageMarks);
        System.out.println("Grade: " + grade);
        System.out.println("Remarks: " + remarks);

        input.close();
    }
}

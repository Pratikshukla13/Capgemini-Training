import java.util.Scanner;

public class BmiCalculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double weightInKg;
        double heightInCm;
        double cmPerMeter = 100.0;

        System.out.print("Enter weight in kg: ");
        weightInKg = input.nextDouble();

        System.out.print("Enter height in cm: ");
        heightInCm = input.nextDouble();

        double heightInMeters = heightInCm / cmPerMeter;
        double bmi = weightInKg / (heightInMeters * heightInMeters);

        String status;

        if (bmi <= 18.4) {
            status = "Underweight";
        } else if (bmi <= 24.9) {
            status = "Normal";
        } else if (bmi <= 39.9) {
            status = "Overweight";
        } else {
            status = "Obese";
        }

        System.out.println("BMI is " + bmi + " and Status is " + status);

        input.close();
    }
}

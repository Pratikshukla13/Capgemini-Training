import java.util.Scanner;

public class HeightConverter {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double heightInCm;
        double cmPerInch = 2.54;
        int inchesPerFoot = 12;

        System.out.print("Enter height in cm: ");
        heightInCm = input.nextDouble();

        double totalInches = heightInCm / cmPerInch;
        int feet = (int) (totalInches / inchesPerFoot);
        double inches = totalInches % inchesPerFoot;

        System.out.println("Your Height in cm is " + heightInCm +
                " while in feet is " + feet + " and inches is " + inches);

        input.close();
    }
}

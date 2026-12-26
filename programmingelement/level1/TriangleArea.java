import java.util.Scanner;

public class TriangleArea {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double base;
        double height;
        double half = 0.5;
        double cmPerInch = 2.54;

        System.out.print("Enter base in cm: ");
        base = input.nextDouble();

        System.out.print("Enter height in cm: ");
        height = input.nextDouble();

        double areaInSqCm = half * base * height;
        double areaInSqInches = areaInSqCm / (cmPerInch * cmPerInch);

        System.out.println("The Area of the triangle in sq in is " + areaInSqInches +
                " and sq cm is " + areaInSqCm);

        input.close();
    }
}

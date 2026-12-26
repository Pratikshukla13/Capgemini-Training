import java.util.Scanner;

public class PowerCalculation {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double base;
        double exponent;

        System.out.print("Enter base: ");
        base = input.nextDouble();

        System.out.print("Enter exponent: ");
        exponent = input.nextDouble();

        double result = Math.pow(base, exponent);

        System.out.println(base + " raised to the power " + exponent + " is " + result);

        input.close();
    }
}

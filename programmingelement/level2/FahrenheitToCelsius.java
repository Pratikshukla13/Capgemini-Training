import java.util.Scanner;

public class FahrenheitToCelsius {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double fahrenheit;
        double offset = 32.0;
        double ratioNumerator = 5.0;
        double ratioDenominator = 9.0;

        System.out.print("Enter temperature in fahrenheit: ");
        fahrenheit = input.nextDouble();

        double celsiusResult = (fahrenheit - offset) * ratioNumerator / ratioDenominator;

        System.out.println("The " + fahrenheit + " fahrenheit is " + celsiusResult + " celsius");

        input.close();
    }
}

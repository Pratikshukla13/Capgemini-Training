import java.util.Scanner;

public class CelsiusToFahrenheit {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double celsius;
        double ratioNumerator = 9.0;
        double ratioDenominator = 5.0;
        double offset = 32.0;

        System.out.print("Enter temperature in celsius: ");
        celsius = input.nextDouble();

        double fahrenheitResult = (celsius * ratioNumerator / ratioDenominator) + offset;

        System.out.println("The " + celsius + " celsius is " + fahrenheitResult + " fahrenheit");

        input.close();
    }
}

import java.util.Scanner;

public class CelsiusToFahrenheit {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double celsius;
        double ratioNumerator = 9.0;
        double ratioDenominator = 5.0;
        double offset = 32.0;

        System.out.print("Enter temperature in Celsius: ");
        celsius = input.nextDouble();

        double fahrenheit = (celsius * ratioNumerator / ratioDenominator) + offset;

        System.out.println("The temperature in Fahrenheit is " + fahrenheit);

        input.close();
    }
}

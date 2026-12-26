import java.util.Scanner;

public class PowerWhile {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int number;
        int power;
        long result = 1;
        int counter = 0;

        System.out.print("Enter a positive integer number: ");
        number = input.nextInt();

        System.out.print("Enter a positive integer power: ");
        power = input.nextInt();

        if (number >= 1 && power >= 1) {
            while (counter != power) {
                result = result * number;
                counter = counter + 1;
            }

            System.out.println(number + " raised to the power " + power + " is " + result);
        } else {
            System.out.println("Please enter positive integers for both number and power");
        }

        input.close();
    }
}

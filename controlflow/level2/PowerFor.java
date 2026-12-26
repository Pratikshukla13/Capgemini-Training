import java.util.Scanner;

public class PowerFor {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int number;
        int power;
        long result = 1;

        System.out.print("Enter a positive integer number: ");
        number = input.nextInt();

        System.out.print("Enter a positive integer power: ");
        power = input.nextInt();

        if (number >= 1 && power >= 1) {
            for (int i = 1; i <= power; i++) {
                result = result * number;
            }

            System.out.println(number + " raised to the power " + power + " is " + result);
        } else {
            System.out.println("Please enter positive integers for both number and power");
        }

        input.close();
    }
}

import java.util.Scanner;

public class GreatestFactorWhile {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int number;
        int greatestFactor = 1;

        System.out.print("Enter a positive integer: ");
        number = input.nextInt();

        if (number >= 1) {
            int counter = number - 1;

            while (counter >= 1) {
                if (number % counter == 0) {
                    greatestFactor = counter;
                    break;
                }
                counter = counter - 1;
            }

            System.out.println("The greatest factor of " + number + " beside itself is " + greatestFactor);
        } else {
            System.out.println("The number " + number + " is not a positive integer");
        }

        input.close();
    }
}

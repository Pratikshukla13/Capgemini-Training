import java.util.Scanner;

public class GreatestFactorFor {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int number;
        int greatestFactor = 1;

        System.out.print("Enter a positive integer: ");
        number = input.nextInt();

        if (number >= 1) {
            for (int i = number - 1; i >= 1; i--) {
                if (number % i == 0) {
                    greatestFactor = i;
                    break;
                }
            }

            System.out.println("The greatest factor of " + number + " beside itself is " + greatestFactor);
        } else {
            System.out.println("The number " + number + " is not a positive integer");
        }

        input.close();
    }
}

import java.util.Scanner;

public class FactorialFor {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int number;

        System.out.print("Enter a natural number: ");
        number = input.nextInt();

        if (number >= 1) {
            long factorial = 1;

            for (int counter = 1; counter <= number; counter++) {
                factorial = factorial * counter;
            }

            System.out.println("The factorial of " + number + " is " + factorial);
        } else {
            System.out.println("The number " + number + " is not a natural number");
        }

        input.close();
    }
}

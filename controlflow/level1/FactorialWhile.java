import java.util.Scanner;

public class FactorialWhile {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int number;

        System.out.print("Enter a positive integer: ");
        number = input.nextInt();

        if (number >= 1) {
            long factorial = 1;
            int counter = 1;

            while (counter <= number) {
                factorial = factorial * counter;
                counter = counter + 1;
            }

            System.out.println("The factorial of " + number + " is " + factorial);
        } else {
            System.out.println("The number " + number + " is not a positive integer");
        }

        input.close();
    }
}

import java.util.Scanner;

public class NaturalSumWhileCompare {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int number;
        int divisor = 2;

        System.out.print("Enter a natural number: ");
        number = input.nextInt();

        if (number >= 1) {
            int formulaSum = number * (number + 1) / divisor;
            int whileSum = 0;
            int counter = 1;

            while (counter <= number) {
                whileSum = whileSum + counter;
                counter = counter + 1;
            }

            boolean isSame = (formulaSum == whileSum);

            System.out.println("Sum using formula is " + formulaSum);
            System.out.println("Sum using while loop is " + whileSum);
            System.out.println("Are both results correct and equal? " + isSame);
        } else {
            System.out.println("The number " + number + " is not a natural number");
        }

        input.close();
    }
}

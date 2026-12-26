import java.util.Scanner;

public class NaturalSumForCompare {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int number;
        int divisor = 2;

        System.out.print("Enter a natural number: ");
        number = input.nextInt();

        if (number >= 1) {
            int formulaSum = number * (number + 1) / divisor;
            int forSum = 0;

            for (int counter = 1; counter <= number; counter++) {
                forSum = forSum + counter;
            }

            boolean isSame = (formulaSum == forSum);

            System.out.println("Sum using formula is " + formulaSum);
            System.out.println("Sum using for loop is " + forSum);
            System.out.println("Are both results correct and equal? " + isSame);
        } else {
            System.out.println("The number " + number + " is not a natural number");
        }

        input.close();
    }
}

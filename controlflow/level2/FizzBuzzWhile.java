import java.util.Scanner;

public class FizzBuzzWhile {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int number;
        int firstDivisor = 3;
        int secondDivisor = 5;

        System.out.print("Enter a positive integer: ");
        number = input.nextInt();

        if (number >= 1) {
            int counter = 1;

            while (counter <= number) {
                if (counter % firstDivisor == 0 && counter % secondDivisor == 0) {
                    System.out.println("FizzBuzz");
                } else if (counter % firstDivisor == 0) {
                    System.out.println("Fizz");
                } else if (counter % secondDivisor == 0) {
                    System.out.println("Buzz");
                } else {
                    System.out.println(counter);
                }

                counter = counter + 1;
            }
        } else {
            System.out.println("The number " + number + " is not a positive integer");
        }

        input.close();
    }
}

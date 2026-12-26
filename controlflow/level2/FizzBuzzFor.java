import java.util.Scanner;

public class FizzBuzzFor {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int number;
        int firstDivisor = 3;
        int secondDivisor = 5;

        System.out.print("Enter a positive integer: ");
        number = input.nextInt();

        if (number >= 1) {
            for (int i = 1; i <= number; i++) {
                if (i % firstDivisor == 0 && i % secondDivisor == 0) {
                    System.out.println("FizzBuzz");
                } else if (i % firstDivisor == 0) {
                    System.out.println("Fizz");
                } else if (i % secondDivisor == 0) {
                    System.out.println("Buzz");
                } else {
                    System.out.println(i);
                }
            }
        } else {
            System.out.println("The number " + number + " is not a positive integer");
        }

        input.close();
    }
}

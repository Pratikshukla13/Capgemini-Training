import java.util.Scanner;

public class DivisibleByFive {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int number;
        int divisor = 5;

        System.out.print("Enter a number: ");
        number = input.nextInt();

        boolean isDivisible = (number % divisor == 0);

        System.out.println("Is the number " + number + " divisible by " + divisor + "? " + isDivisible);

        input.close();
    }
}

import java.util.Scanner;

public class OddEvenPrinter {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int number;
        int divisor = 2;

        System.out.print("Enter a natural number: ");
        number = input.nextInt();

        if (number >= 1) {
            for (int i = 1; i <= number; i++) {
                if (i % divisor == 0) {
                    System.out.println(i + " is even number");
                } else {
                    System.out.println(i + " is odd number");
                }
            }
        } else {
            System.out.println("The number " + number + " is not a natural number");
        }

        input.close();
    }
}

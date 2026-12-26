import java.util.Scanner;

public class MultiplesBelow100For {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int number;
        int upperLimit = 100;

        System.out.print("Enter a positive integer less than " + upperLimit + ": ");
        number = input.nextInt();

        if (number >= 1 && number < upperLimit) {
            System.out.println("The multiples of " + number + " below " + upperLimit + " are:");
            for (int i = upperLimit - 1; i >= 1; i--) {
                if (i % number == 0) {
                    System.out.println(i);
                }
            }
        } else {
            System.out.println("Please enter a positive integer less than " + upperLimit);
        }

        input.close();
    }
}

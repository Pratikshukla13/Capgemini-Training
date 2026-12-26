import java.util.Scanner;

public class MultiplesBelow100While {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int number;
        int upperLimit = 100;

        System.out.print("Enter a positive integer less than " + upperLimit + ": ");
        number = input.nextInt();

        if (number >= 1 && number < upperLimit) {
            int counter = upperLimit - 1;

            System.out.println("The multiples of " + number + " below " + upperLimit + " are:");
            while (counter >= 1) {
                if (counter % number == 0) {
                    System.out.println(counter);
                }
                counter = counter - 1;
            }
        } else {
            System.out.println("Please enter a positive integer less than " + upperLimit);
        }

        input.close();
    }
}

import java.util.Scanner;

public class DigitCounter {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int number;
        int count = 0;
        int baseDivisor = 10;

        System.out.print("Enter an integer: ");
        number = input.nextInt();

        int temp = number;

        if (temp == 0) {
            count = 1;
        } else {
            while (temp != 0) {
                temp = temp / baseDivisor;
                count = count + 1;
            }
        }

        System.out.println("The number of digits in " + number + " is " + count);

        input.close();
    }
}

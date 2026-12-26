import java.util.Scanner;

public class ArmstrongNumberChecker {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int number;
        int sum = 0;
        int baseDivisor = 10;

        System.out.print("Enter a number: ");
        number = input.nextInt();

        int originalNumber = number;

        while (originalNumber != 0) {
            int digit = originalNumber % baseDivisor;
            int cube = digit * digit * digit;
            sum = sum + cube;
            originalNumber = originalNumber / baseDivisor;
        }

        if (sum == number) {
            System.out.println(number + " is an Armstrong Number");
        } else {
            System.out.println(number + " is not an Armstrong Number");
        }

        input.close();
    }
}

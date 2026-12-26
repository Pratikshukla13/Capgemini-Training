import java.util.Scanner;

public class HarshadNumberChecker {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int number;
        int sum = 0;
        int baseDivisor = 10;

        System.out.print("Enter a number: ");
        number = input.nextInt();

        int temp = number;

        while (temp != 0) {
            int digit = temp % baseDivisor;
            sum = sum + digit;
            temp = temp / baseDivisor;
        }

        if (sum != 0 && number % sum == 0) {
            System.out.println(number + " is a Harshad Number");
        } else {
            System.out.println(number + " is not a Harshad Number");
        }

        input.close();
    }
}

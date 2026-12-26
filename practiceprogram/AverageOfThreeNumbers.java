import java.util.Scanner;

public class AverageOfThreeNumbers {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double number1;
        double number2;
        double number3;
        double count = 3.0;

        System.out.print("Enter first number: ");
        number1 = input.nextDouble();

        System.out.print("Enter second number: ");
        number2 = input.nextDouble();

        System.out.print("Enter third number: ");
        number3 = input.nextDouble();

        double average = (number1 + number2 + number3) / count;

        System.out.println("The average of the three numbers is " + average);

        input.close();
    }
}

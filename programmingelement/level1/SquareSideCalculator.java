import java.util.Scanner;

public class SquareSideCalculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double perimeter;
        int numberOfSides = 4;

        System.out.print("Enter perimeter of the square: ");
        perimeter = input.nextDouble();

        double side = perimeter / numberOfSides;

        System.out.println("The length of the side is " + side + " whose perimeter is " + perimeter);

        input.close();
    }
}

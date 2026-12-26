import java.util.Scanner;

public class RectanglePerimeter {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double length;
        double width;
        double multiplier = 2.0;

        System.out.print("Enter length of the rectangle: ");
        length = input.nextDouble();

        System.out.print("Enter width of the rectangle: ");
        width = input.nextDouble();

        double perimeter = multiplier * (length + width);

        System.out.println("The perimeter of the rectangle is " + perimeter);

        input.close();
    }
}

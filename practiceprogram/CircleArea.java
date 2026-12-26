import java.util.Scanner;

public class CircleArea {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double radius;
        double pi = Math.PI;

        System.out.print("Enter radius of the circle: ");
        radius = input.nextDouble();

        double area = pi * radius * radius;

        System.out.println("The area of the circle is " + area);

        input.close();
    }
}

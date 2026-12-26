import java.util.Scanner;

public class CylinderVolume {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double radius;
        double height;
        double pi = Math.PI;

        System.out.print("Enter radius of the cylinder: ");
        radius = input.nextDouble();

        System.out.print("Enter height of the cylinder: ");
        height = input.nextDouble();

        double volume = pi * radius * radius * height;

        System.out.println("The volume of the cylinder is " + volume);

        input.close();
    }
}

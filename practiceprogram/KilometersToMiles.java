import java.util.Scanner;

public class KilometersToMiles {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double kilometers;
        double milesPerKm = 0.621371;

        System.out.print("Enter distance in kilometers: ");
        kilometers = input.nextDouble();

        double miles = kilometers * milesPerKm;

        System.out.println(kilometers + " km in miles is " + miles);

        input.close();
    }
}

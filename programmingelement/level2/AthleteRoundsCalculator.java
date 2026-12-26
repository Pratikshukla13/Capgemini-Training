import java.util.Scanner;

public class AthleteRoundsCalculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double side1;
        double side2;
        double side3;
        int targetDistanceInKm = 5;
        double metersPerKm = 1000.0;
        double targetDistanceInMeters = targetDistanceInKm * metersPerKm;

        System.out.print("Enter side 1 in meters: ");
        side1 = input.nextDouble();

        System.out.print("Enter side 2 in meters: ");
        side2 = input.nextDouble();

        System.out.print("Enter side 3 in meters: ");
        side3 = input.nextDouble();

        double perimeter = side1 + side2 + side3;
        double totalRounds = targetDistanceInMeters / perimeter;

        System.out.println("The total number of rounds the athlete will run is " + totalRounds +
                " to complete " + targetDistanceInKm + " km");

        input.close();
    }
}

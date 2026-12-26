import java.util.Scanner;

public class TravelComputation {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int minutesPerHour = 60;

        System.out.print("Enter traveler name: ");
        String name = input.nextLine();

        System.out.print("Enter starting city: ");
        String fromCity = input.nextLine();

        System.out.print("Enter via city: ");
        String viaCity = input.nextLine();

        System.out.print("Enter destination city: ");
        String toCity = input.nextLine();

        System.out.print("Enter distance from " + fromCity + " to " + viaCity + " in miles: ");
        double distanceFromToVia = input.nextDouble();

        System.out.print("Enter hours taken from " + fromCity + " to " + viaCity + ": ");
        int hoursFromToVia = input.nextInt();

        System.out.print("Enter minutes taken from " + fromCity + " to " + viaCity + ": ");
        int minutesFromToVia = input.nextInt();

        System.out.print("Enter distance from " + viaCity + " to " + toCity + " in miles: ");
        double distanceViaToFinalCity = input.nextDouble();

        System.out.print("Enter hours taken from " + viaCity + " to " + toCity + ": ");
        int hoursViaToFinalCity = input.nextInt();

        System.out.print("Enter minutes taken from " + viaCity + " to " + toCity + ": ");
        int minutesViaToFinalCity = input.nextInt();

        int timeFromToVia = hoursFromToVia * minutesPerHour + minutesFromToVia;
        int timeViaToFinalCity = hoursViaToFinalCity * minutesPerHour + minutesViaToFinalCity;
        double totalDistance = distanceFromToVia + distanceViaToFinalCity;
        int totalTime = timeFromToVia + timeViaToFinalCity;

        System.out.println("The Total Distance travelled by " + name + " from " +
                fromCity + " to " + toCity + " via " + viaCity +
                " is " + totalDistance + " miles and the Total Time taken is " +
                totalTime + " minutes");

        input.close();
    }
}

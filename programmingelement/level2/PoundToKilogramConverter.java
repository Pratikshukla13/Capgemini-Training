import java.util.Scanner;

public class PoundToKilogramConverter {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double weight;
        double kgPerPound = 2.2;

        System.out.print("Enter weight in pounds: ");
        weight = input.nextDouble();

        double weightInKg = weight * kgPerPound;

        System.out.println("The weight of the person in pound is " + weight +
                " and in kg is " + weightInKg);

        input.close();
    }
}

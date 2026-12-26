import java.util.Scanner;

public class SimpleInterestCalculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double principal;
        double rate;
        double time;
        double percentDivisor = 100.0;

        System.out.print("Enter principal amount: ");
        principal = input.nextDouble();

        System.out.print("Enter rate of interest: ");
        rate = input.nextDouble();

        System.out.print("Enter time in years: ");
        time = input.nextDouble();

        double simpleInterest = (principal * rate * time) / percentDivisor;

        System.out.println("The Simple Interest is " + simpleInterest + " for Principal " +
                principal + ", Rate of Interest " + rate + " and Time " + time);

        input.close();
    }
}

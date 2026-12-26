import java.util.Scanner;

public class EmployeeBonusCalculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double salary;
        int yearsOfService;
        int minimumServiceYears = 5;
        double bonusPercent = 5.0;
        double percentDivisor = 100.0;
        double bonus = 0.0;

        System.out.print("Enter salary: ");
        salary = input.nextDouble();

        System.out.print("Enter years of service: ");
        yearsOfService = input.nextInt();

        if (yearsOfService > minimumServiceYears) {
            bonus = (salary * bonusPercent) / percentDivisor;
        }

        System.out.println("The bonus amount is INR " + bonus);

        input.close();
    }
}

import java.util.Scanner;

public class LeapYearSingleIf {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int year;
        int gregorianStartYear = 1582;
        int divisor4 = 4;
        int divisor100 = 100;
        int divisor400 = 400;

        System.out.print("Enter a year: ");
        year = input.nextInt();

        if (year >= gregorianStartYear &&
                ((year % divisor4 == 0 && year % divisor100 != 0) || (year % divisor400 == 0))) {
            System.out.println(year + " is a Leap Year");
        } else {
            System.out.println(year + " is not a Leap Year");
        }

        input.close();
    }
}

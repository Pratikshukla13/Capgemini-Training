import java.util.Scanner;

public class MultiplicationTable6To9 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int number;
        int startMultiplier = 6;
        int endMultiplier = 9;

        System.out.print("Enter a number: ");
        number = input.nextInt();

        for (int i = startMultiplier; i <= endMultiplier; i++) {
            int result = number * i;
            System.out.println(number + " * " + i + " = " + result);
        }

        input.close();
    }
}

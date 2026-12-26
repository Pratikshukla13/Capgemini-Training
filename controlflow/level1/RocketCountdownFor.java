import java.util.Scanner;

public class RocketCountdownFor {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int startValue;

        System.out.print("Enter countdown start value: ");
        startValue = input.nextInt();

        for (int counter = startValue; counter >= 1; counter--) {
            System.out.println(counter);
        }

        input.close();
    }
}

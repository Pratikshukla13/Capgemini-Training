import java.util.Scanner;

public class YoungestAndTallestFriend {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String friend1 = "Amar";
        String friend2 = "Akbar";
        String friend3 = "Anthony";

        System.out.print("Enter age of " + friend1 + ": ");
        int age1 = input.nextInt();
        System.out.print("Enter height of " + friend1 + ": ");
        double height1 = input.nextDouble();

        System.out.print("Enter age of " + friend2 + ": ");
        int age2 = input.nextInt();
        System.out.print("Enter height of " + friend2 + ": ");
        double height2 = input.nextDouble();

        System.out.print("Enter age of " + friend3 + ": ");
        int age3 = input.nextInt();
        System.out.print("Enter height of " + friend3 + ": ");
        double height3 = input.nextDouble();

        String youngestFriend = friend1;
        int youngestAge = age1;

        if (age2 < youngestAge) {
            youngestAge = age2;
            youngestFriend = friend2;
        }
        if (age3 < youngestAge) {
            youngestAge = age3;
            youngestFriend = friend3;
        }

        String tallestFriend = friend1;
        double tallestHeight = height1;

        if (height2 > tallestHeight) {
            tallestHeight = height2;
            tallestFriend = friend2;
        }
        if (height3 > tallestHeight) {
            tallestHeight = height3;
            tallestFriend = friend3;
        }

        System.out.println("The youngest friend is " + youngestFriend + " with age " + youngestAge);
        System.out.println("The tallest friend is " + tallestFriend + " with height " + tallestHeight);

        input.close();
    }
}

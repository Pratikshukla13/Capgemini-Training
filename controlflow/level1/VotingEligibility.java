import java.util.Scanner;

public class VotingEligibility {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int age;
        int minimumVotingAge = 18;

        System.out.print("Enter age: ");
        age = input.nextInt();

        if (age >= minimumVotingAge) {
            System.out.println("The person's age is " + age + " and can vote.");
        } else {
            System.out.println("The person's age is " + age + " and cannot vote.");
        }

        input.close();
    }
}

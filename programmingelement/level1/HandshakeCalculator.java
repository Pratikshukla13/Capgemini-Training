import java.util.Scanner;

public class HandshakeCalculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int numberOfStudents;
        int pairDivisor = 2;

        System.out.print("Enter number of students: ");
        numberOfStudents = input.nextInt();

        int maxHandshakes = (numberOfStudents * (numberOfStudents - 1)) / pairDivisor;

        System.out.println("The maximum number of possible handshakes among " +
                numberOfStudents + " students is " + maxHandshakes);

        input.close();
    }
}

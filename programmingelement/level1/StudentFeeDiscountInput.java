import java.util.Scanner;

public class StudentFeeDiscountInput {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double fee;
        double discountPercent;
        double percentDivisor = 100;

        System.out.print("Enter student fee: ");
        fee = input.nextDouble();

        System.out.print("Enter discount percent: ");
        discountPercent = input.nextDouble();

        double discount = (fee * discountPercent) / percentDivisor;
        double finalFee = fee - discount;

        System.out.println("The discount amount is INR " + discount +
                " and final discounted fee is INR " + finalFee);

        input.close();
    }
}

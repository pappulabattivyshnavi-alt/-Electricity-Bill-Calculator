import java.util.Scanner;

public class ElectricityBill {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter units consumed: ");
        int units = sc.nextInt();

        double bill = 0;

        if (units <= 100) {
            bill = units * 2;
        } else if (units <= 200) {
            bill = 200 + (units - 100) * 3;
        } else {
            bill = 500 + (units - 200) * 5;
        }

        System.out.println("Electricity Bill: Rs. " + bill);
        sc.close();
    }
}

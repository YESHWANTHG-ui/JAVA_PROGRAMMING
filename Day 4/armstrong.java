
import java.util.Scanner;

public class armstrong {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number");
        int n = sc.nextInt();

        int original = n;
        int digit = 0;
        int n2 = n;

        // Count digits
        while (n2 != 0) {
            n2 = n2 / 10;
            digit++;
        }

        int total = 0;
        int n1 = original;

        // Calculate Armstrong sum
        while (n1 != 0) {
            int l = n1 % 10;
            total = total + (int)Math.pow(l, digit);
            n1 = n1 / 10;
        }

        if (total == original) {
            System.out.println("It is Armstrong.");
        } else {
            System.out.println("It is not Armstrong.");
        }
    }
}

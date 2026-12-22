
import java.util.Scanner;

public class PerfectNumber {

    public static boolean isPerfectNumber(int n) {

        if (n <= 1) {
            return false;
        }

        int sum = 0;

        for (int i = 1; i < n; i++) {
            if (n % i == 0) {
                sum = sum + i;
            }
        }

        return sum == n;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        System.out.println(isPerfectNumber(n));

        sc.close();
    }
}

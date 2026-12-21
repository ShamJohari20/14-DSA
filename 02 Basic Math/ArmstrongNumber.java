import java.util.Scanner;

public class ArmstrongNumber {

    public static boolean isArmstrong(int n) {
        int sum = 0;
        int num = n;
        int power = String.valueOf(n).length();
        while(n>0){
            int digit = n % 10;
            sum += Math.pow(digit,power);
            n = n/10;
        }

        return sum==num;
    }

    static void main() {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println(isArmstrong(n));
    }
}

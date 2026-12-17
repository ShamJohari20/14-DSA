import java.util.Scanner;

public class Palindrome {
    public static boolean isPalindrome(int number) {
        int rev = 0;
        int n = number;
        while (number > 0) {
            int digit = number % 10;
            rev = rev * 10 + digit;
            number = number / 10;

        }
        return rev == n;
    }

    static void main() {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println(isPalindrome(n) ? "palindrome" : "not palindrome");
    }
}

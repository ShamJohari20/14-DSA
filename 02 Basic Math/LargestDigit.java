import java.util.Scanner;

public class LargestDigit {

    public static int largestDigit(int n) {
        int largest = Integer.MIN_VALUE;
        while(n>0){
            int digit =  n%10;
            largest = Math.max(largest,digit);
            n/=10;
        }

        return largest;

    }

    static void main() {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println(largestDigit(n));
    }

}

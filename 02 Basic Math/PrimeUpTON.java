import java.util.Scanner;

public class PrimeUpTON {

    public static boolean isPrime(int number) {
        int counter = 0;

        for (int i = 1; i * i <= number; i++) {
            if (number % i == 0) {
                counter++;

                int p = number/i;

                if(p!=i){
                    counter++;
                }

            }
        }

        return counter == 2;
    }

    public static int primeUpto(int number) {
        int counter = 0;
        for (int i = 2; i <= number; i++) {
            if(isPrime(i)){
                counter++;
            }
        }
        return counter;
    }

    static void main() {
        Scanner input = new Scanner(System.in);
        int number = input.nextInt();
        int ans = primeUpto(number);
        System.out.println(ans);
    }
}

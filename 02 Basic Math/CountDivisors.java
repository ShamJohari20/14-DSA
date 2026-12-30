public class CountDivisors {

    public static int countDivisors(int n) {
        int count = 0;

        for (int i = 1; i * i <= n; i++) {
            if (n % i == 0) {
                if (i * i == n) {
                    count += 1;
                } else {
                    count += 2;
                }
            }
        }

        return count;
    }

    public static void main(String[] args) {
        int n = 12;
        System.out.println(countDivisors(n));
    }
}



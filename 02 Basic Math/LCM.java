class LCM {

    // Find GCD using Euclidean Algorithm
    private int gcd(int a, int b) {
        while (b != 0) {
            int remainder = a % b;
            a = b;
            b = remainder;
        }

        return a;
    }

    // Find LCM of two positive integers
    public long findLCM(int n1, int n2) {

        if (n1 == 0 || n2 == 0) {
            return 0;
        }

        int commonGcd = gcd(n1, n2);

        return (long) (n1 / commonGcd) * n2;
    }


    public static void main(String[] args) {

        int n1 = 14;
        int n2 = 8;

        LCM obj = new LCM();

        System.out.println(obj.findLCM(n1, n2));
    }
    
}

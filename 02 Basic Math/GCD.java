class GCD {
    public int gcd(int a, int b) {
        a = Math.abs(a);
        b = Math.abs(b);

        if (a == 0 && b == 0) {
            return 0;
        }

        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }

        return a;
    }

    public static void main(String[] args) {
        GCD obj = new GCD();

        System.out.println(obj.gcd(48, 18)); // Output: 6
    }
}
public class FindOddDigit {
    static void main() {
        findOddDigit(15);
    }

    public static void findOddDigit(int n){
        int count = 0;
        while(n>0){
            int temp = n%10;
            if(temp%2==1){
                count++;
            }
            n = n/10;
        }
        System.out.println(count);
    }
}

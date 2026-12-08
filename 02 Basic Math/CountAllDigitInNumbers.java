import java.util.Scanner;

public class  CountAllDigitInNumbers{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the number : ");
        int n = input.nextInt();
        countAllDigits(n);
    }

    public static void countAllDigits(int n){
        int count = 0;
        while(n>0){
            n = n/10;
            count++;
        }
        System.out.println(count);
    }

}
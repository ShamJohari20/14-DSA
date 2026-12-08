
import java.util.Scanner;


public class pattern1 {

    public static void patt1(int n){
        for(int i=1;i<=n;i++){
            /**
             *  for space
             */
            for(int j=1; j<=n-i; j++){
                System.out.print(" ");
            }

            /**
             * for pattern
             */
            for(int j=1; j<=2*i-1; j++){
                System.out.print("*");
            }

            /**
             *  for space
             */
            for(int j=1; j<=n-i; j++){
                System.out.print(" ");
            }

            System.out.println();
        }
    }


    public static void main (String args []){
        Scanner scn = new Scanner(System.in);
        int n = scn.nextInt();

        patt1(n);

    }
}

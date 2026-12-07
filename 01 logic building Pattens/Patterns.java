import java.util.Scanner;

class Patterns{

    public static void simplePattren1(final int r, final int c){
        for(int i=0; i<r; i++){
            for(int j=0; j<c; j++){
                System.out.print("*");
            }
            System.out.println();

        }

    }

    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of rows and columns");
        int r = sc.nextInt();
        int c = sc.nextInt();

        simplePattren1(r,c);

    }
}
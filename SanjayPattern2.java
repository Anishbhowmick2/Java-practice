
import java.util.Scanner;

public class SanjayPattern2 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {

            if (i == 1) {
                for (int j = 1; j <= 2 * n - 1; j++) {
                    System.out.print("* ");
                }
            } else {
                // Left stars
                for (int j = 1; j <= (n - i) + 1; j++) {
                    System.out.print("* ");
                }
                // Middle spaces
                for (int j = 1; j <= 2 * i - 3; j++) {
                    System.out.print("  ");
                }
                // Right stars
                for (int j = 1; j <= (n - i) + 1; j++) {
                    System.out.print("* ");
                }
            }
            System.out.println();
        }

        for (int i = 1; i < n; i++){
            if (i == n) {
                for (int j = 1; j <= 2 * (n - i) - 1; j++) {
                    System.out.print("* ");
                }
            }else{
                //down right
                for (int  j = 1 ; j <= i ; j++){
                    System.out.print("* ");
                }

                // space
                for (int j = 1; j <= 2*(n-i) - 1; j++) {
                    System.out.print("  ");
                }

                // down left
                for (int j = 1 ; j <= i ; j++ ){
                    System.out.print("* ");

                }

            }


            System.out.println();



    }
 }
}
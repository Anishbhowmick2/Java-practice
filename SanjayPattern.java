
import java.util.Scanner;

public class SanjayPattern {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {

            if (i == 1) {
                for (int j = 1; j <= 2 * (n-i) + 1; j++) {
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
    }
}


//public class SanjayPattern {
//    public static void main(String[] args) {
//
//        Scanner sc = new Scanner(System.in);
//           int n = sc.nextInt();
//        for(int  i = 1 ; i < n ; i++){
//
//            for (int j = 0 ; j <= (n - i)+1 ; j++){
//                System.out.print("* ");
//            }
//
//        }
//
//        for(int  i = 1 ; i < n ; i++){
//
//            for (int j = 0 ; j < i-1 ; j++){
//                System.out.print(" ");
//            }
//            for(int j = 0 ; j <= (n - i) + 1 ; j++){
//                System.out.print("* ");
//            }
//
//            System.out.println();
//        }
//    }
//}
import java.util.Scanner;

public class SanjayPattern {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        for (int  i = 1 ; i <= n ; i++){
            for (int j = 0; j <= (n - i) + 1 ; j++){
                System.out.print("* ");
            }

            for(int j = 1; j <= n-1 ; j++){
                System.out.print(" ");
            }
            for(int k = 1 ; k <= n-1 ; k++){
                for(int j = 1 ; j <= i-1 ; j++ ){
                    System.out.print(" ");
                }
            }

            for (int l = 0 ; l <= (n-i)+1 ; l++){
                System.out.print("* ");

            }

            System.out.println();
        }
    }

}

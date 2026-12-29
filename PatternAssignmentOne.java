
import java.util.Scanner;

public class PatternAssignmentOne {

    public static void main(String[] args) {

        System.out.println("Enter the range:");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        System.out.println("first pattern");
        int num = 1;

        for (int i = 1; i <= n; i++) {

            if (i % 2 != 0) {

                for (int j = 1; j <= n; j++) {
                    System.out.print(num + " ");
                    num++;
                }

            } else {

                int start = num + (n - 1);

                for (int j = 1; j <= n; j++) {
                    System.out.print(start + " ");
                    start--;
                }

                num += n;
            }

            System.out.println();
        }


        System.out.println("2nd pattern");

        for (int i = 1; i <= n; i++) {

            for (int j = 1; j <= n; j++) {
                System.out.print((char)('A' + j - 1) + " ");
            }

            System.out.println();
        }


        System.out.println("3rd pattern");

        char ch = 'A';

        for (int i = 1; i <= n; i++) {

            for (int j = 1; j <= n; j++) {
                System.out.print(ch + " ");
                ch++;
            }

            System.out.println();
        }


    }
}

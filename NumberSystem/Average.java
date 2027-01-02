package NumberSystem;

import java.util.Scanner;

public class Average {
    public static void main(String[] args) {


        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int count = 0;
        int digit = 0;
        int sum = 0;
        int average ;

        while(n != 0 ){
            digit = n % 10;
            n = n/10;
            count++;
            sum += digit;
        }
        average  = sum / count ;

        System.out.println(average);
    }
}


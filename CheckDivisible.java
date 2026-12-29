import java.util.Scanner;

public class CheckDivisible {

    public static void main(String[] args) {

        System.out.println("enter the number");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        if(n % 55 == 0){
            System.out.println("Divisible");
        }else {
            System.out.println("not divisible");
        }
    }
}

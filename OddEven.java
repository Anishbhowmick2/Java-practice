import java.util.Scanner;
public class OddEven {

    public static void main(String[] args) {
        System.out.println("Enter the number");

        Scanner sc =  new Scanner(System.in);
        int n = sc.nextInt();
        if(n%2 == 0){
            System.out.println("its a EVEN number");
        }else {
            System.out.println("It's odd");
        }

    }
}

//write a java programme to find the largest among two numbers
//write a java programme to find the largest among three numbers


import java.util.Scanner;

public class Test {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int input = Integer.parseInt(sc.nextLine().trim());
        for(int rows=1;rows<=input;rows++){
            if(rows==1){
                for(int stars=1;stars<=2*input-1;stars++){
                    System.out.print("* ");
                }
            }else {
                for (int stars = 1; stars <= input - rows + 1; stars++) {
                    System.out.print("* ");
                }
                for (int spaces = 1; spaces <= 2 * rows - 3; spaces++) {
                    System.out.print("  ");
                }
                for (int stars = 1; stars <= input - rows + 1; stars++) {
                    System.out.print("* ");
                }
            }
            System.out.println();
        }
    }
}
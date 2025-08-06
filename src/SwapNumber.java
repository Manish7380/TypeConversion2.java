import java.util.Scanner;
public class SwapNumber {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the first number:");
        int a = input.nextInt();
        System.out.println("Enter the second value:");
        int b = input.nextInt();
        int c = a;
        a  = b;
        b = c;
        System.out.println("Swapping done");
        System.out.println("Value of a is :" + a );
        System.out.println("Value of a is :" + b );

    }


}

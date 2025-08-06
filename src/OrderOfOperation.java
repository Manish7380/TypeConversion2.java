import java.util.Scanner;
public class OrderOfOperation {
    public static void main(String[] args){
        int a1 = 5;

        Scanner input = new Scanner(System.in);
        System.out.println("Enter the value of x1:");
        int x = input.nextInt();
         a1 += x;
        System.out.println("The value is:" + a1);
         System.out.println("Enter the value of x2:");
        int x1 = input.nextInt();
        a1 += x1;
        System.out.println("The value is:" + a1);
        System.out.println("Enter the value of x3:");
        int x3 = input.nextInt();
        a1 += x3;
        System.out.println("The value is:" + a1);
        System.out.println("Enter the value of x4:");
        int x4 = input.nextInt();
        a1 += x4;
        System.out.println("The value is:" + a1);
    }
}

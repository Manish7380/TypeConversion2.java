import java.util.Scanner;
public class Parimeter {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the first value:");
        double a = input.nextDouble();
        System.out.println("Enter the second value:");
        double b = input.nextDouble();
        System.out.println("Enter the third value:");
        double c = input.nextDouble();
        System.out.println("Enter the fourth value:");
        double d = input.nextDouble();
        double parameter = a + b + c + d;
        System.out.println("The value of parameter is: " +parameter);



    }
}

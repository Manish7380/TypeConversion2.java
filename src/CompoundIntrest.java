import java.util.Scanner;
public class CompoundIntrest {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the value of principle:");
        int P = input.nextInt();
        System.out.println("Enter the value of rate:");
        float R = input.nextFloat();
        System.out.println("Enter the value of time:");
        float Year = input.nextFloat();
        double COMPOUND = P*Math.pow((1 + R/100), Year);
        System.out.println("Enter the value of compound : " + COMPOUND);

    }

}

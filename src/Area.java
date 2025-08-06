import java.util.Scanner;
public class Area {
    public static void main(String[] args){
        System.out.println("Find the value of area");
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the value of base:");
        int base = input.nextInt();
        System.out.println("Enter the value of height:");
        int height = input.nextInt();
        double Area = 0.5 * base * height;
        System.out.println("The value of area is:" + Area);

    }
}

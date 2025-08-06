import java.util.Scanner;
public class LCM {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the first value:");
        int first = input.nextInt();
        System.out.println("Enter the second value:");
        int second = input.nextInt();
        int Lcm = lcm(first, second);
        System.out.println("LCM  of two number =" +Lcm);

    }
    public static int lcm(int first, int second){
        int i = 1;
        while (true){
            int factor = first*i;
            if ( factor % second == 0){
                return factor;

            }
            i++;
        }
    }
}

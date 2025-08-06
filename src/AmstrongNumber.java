import java.util.Scanner;
public class AmstrongNumber {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter a number : ");
        int num = input.nextInt();
        boolean Amstrong = AmstrongFind(num);
        if (Amstrong) {
            System.out.print("The given number is armstrong");
        } else {
            System.out.println("Given number is not armstrong");
        }

    }

    public static boolean AmstrongFind(int num) {
        int NumOfDigit = NumOfDigit(num);
        int finalNumber = 0;
        while (num > 0){
            int lastDigit = num % 10;
            num /= 10;
            finalNumber += Power(lastDigit, NumOfDigit);
        }
        return finalNumber == num;
    }

    public static int Power(int num1, int num2) {
        int result = 1;
        int i = 0;
        while (i < num2){
            result *= num1;
            i++;

        }
        return result;

    }

    public static int NumOfDigit(int num) {
        int digits = 0;
        while (num > 0) {
            digits++;
            num /= 10;
        }
        return digits;
    }
}

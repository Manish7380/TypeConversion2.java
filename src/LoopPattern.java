import java.util.Scanner;
public class LoopPattern {
    public static void main(String[] args) {


        Scanner input = new Scanner(System.in);
        System.out.println("Enter the number to know the number of row needed: ");
        int maxRows = input.nextInt();
        printFirstPattern( maxRows);
        printReverseRightHalfPyramid( maxRows);
        printPyramid(maxRows);
    }
    public static void printPyramid(int maxRows){
        System.out.println("\nHere is Left Half Pyramid");
        int rows = maxRows;
        while (rows > 0){
            //this prints spaces
            int j = 0;
            while (j < rows -1){
                System.out.print("  ");
                j++;
            }
            int i = 0;
            while (i <= (maxRows-rows)) {
                System.out.print("* ");
                i++;
            }
            System.out.println();
            rows--;
        }
    }
    public static void printReverseRightHalfPyramid(int maxRows){
        int rows = maxRows;
        while( rows > 0 ){
            System.out.print("* ");
            int i = 1;
            while ( i < rows){
                System.out.print("* ");
                i++;
            }
            System.out.println();
            rows--;

        }
    }

    public static void printFirstPattern(int maxRows) {
            int rows = 0;
            while(rows < maxRows){
                System.out.print("*");
                int i =0;
                while( i < rows){
                    System.out.print(" *");
                    i++;
                }
                System.out.println();
                rows++;
            }
    }
}
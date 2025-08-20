import java.util.Scanner;
public class ArraySearching {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        int[] arr = { 3,6,8,87,65,23,9,98,34};
        System.out.print("Enter the value to search : ");
        int num = input.nextInt();
        int Finded = FindNum(arr,num);
        if(Finded != -1){
            System.out.println("Your number was found "+ Finded);
        }else {
            System.out.print("Your number was not found");
        }
    }
    public static int FindNum(int[] arr, int num ){
        int index = 0;
        while(index < arr.length){
            if(arr[index] == num){
               return index;
            }
            index++;
        }
        return -1;
    }
}

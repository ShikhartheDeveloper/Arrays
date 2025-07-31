import java.util.Scanner;
public class ReverseWithSwapInMethods {

    public static void printArray(int[] arr){
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }

    public static void reverseArray(int[] arr , int i , int j){
         int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
    }
    public static void main(String[] args) {
        Scanner sc =  new Scanner(System.in);
        System.out.print("Enter the size of the array: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter the elements of the array:");
        for(int i=0;i<arr.length;i++){
            arr[i] = sc.nextInt();
        }
        // we want to print the array with the method calling
        printArray(arr);

        // we want to reverse the array using swap in methods
        int i=0 , j=arr.length-1;
        while(i<j){
           reverseArray(arr, i, j);
            i++;
            j--;
        }
        System.out.println("Reversed Array:");
        printArray(arr);

    }
}

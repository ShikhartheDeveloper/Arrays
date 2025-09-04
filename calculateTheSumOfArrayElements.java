
import java.util.Scanner;
public class calculateTheSumOfArrayElements {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of elements in the array: ");
        int n = sc.nextInt();
        int arr[] = new int[n];
        System.out.println("Enter the elements of the array:"); 
        for(int i=0; i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("Elements of the array are: ");
        // now we want to print the elements of the array
          for(int i=0; i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }

        // now we want to calculate the sum of the elements of the array
        int count =0;
        int sum = 0;
        for(int i=0;i<arr.length;i++){
            sum += arr[i];
            count++;
        }
        System.out.println("\nThe number of elements in the array are :-    "+count);
        System.out.println("\nThe sum of all arrays elements are   :-    "+sum);
    }
}

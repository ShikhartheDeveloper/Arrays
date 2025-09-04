import java.util.Scanner;
public class InitializationOfArray {
    public static void main(String[] args) {
        int arr[] = new int[6];
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter 6 elements for the array:");
        for(int i = 0 ; i<arr.length;i++){
            arr[i]= sc.nextInt();
        }
        System.out.println("The elements in the array are:");
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        
    }
    
}

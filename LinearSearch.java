import java.util.Scanner;
public class LinearSearch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of elements in the array: ");
        int n = sc.nextInt();
        int arr[]  = new int[n];
        System.out.println("Enter the elements of the array:");
        for(int  i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("Elements of the array are: ");
        for(int  i=0;i<arr.length;i++){
           System.out.print(arr[i]+" ");
        }
        System.out.print("\nEnter the element to search: ");
        int key = sc.nextInt();
        boolean flag = false;
        for(int i=0;i<arr.length;i++){
            if(arr[i]==key){
                flag = true;
                break;
            }
        }
        if(flag==false){
            System.out.println("Element not found in the array.");
        } else {
            System.out.println("Element found in the array.");
        }
    }
    
}

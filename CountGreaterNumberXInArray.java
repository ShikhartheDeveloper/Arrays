
import java.util.Scanner;
public class CountGreaterNumberXInArray {
    public static void main(String[] args) {
        int[] arr = {23,45,26,11,9,3,88};
        Scanner sc =  new Scanner(System.in);
        System.out.println("Enter the value of x: ");
        int x = sc.nextInt();
        int count=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]>x){
                count++;
            }
        }
        System.out.println("The count of numbers greater than " + x + " is: " + count);
    }
    
}

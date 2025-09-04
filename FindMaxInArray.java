import java.util.Scanner;
public class FindMaxInArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int arr[] = {-9,-1,-3,-88,-67};
        int max = arr[0];
        for(int i=0;i<arr.length;i++){
            if(max<arr[i]){
                max = arr[i];
            }
        }
        System.out.println("The maximum element in the array is: " + max);
    }
}

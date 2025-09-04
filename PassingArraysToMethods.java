public class PassingArraysToMethods {
    public static void change(int[]arr){
        arr[2]=90;
    }
    public static void main(String[] args){
        int arr[] = {1,2,3,4,5,6,7};
        System.out.println("The elements of the array are: ");

// in the array the passing method is by reference , not the value


        System.out.println(arr[2]);
       change(arr);
       System.out.println(arr[2]);
    }
    
}

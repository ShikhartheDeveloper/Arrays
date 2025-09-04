public class ReverseArrayElements {
    public static void main(String[] args) {
       int[] arr = {1,2,3,4,5};
       // we want to print the array
       for(int i=0;i<arr.length;i++){
        System.out.print(arr[i]+" ");
       }
       // now we want to reverse the array

       System.out.println("\nReversed Array:");
       for(int i=arr.length-1;i>=0;i--){
        System.out.print(arr[i]+" ");
       }
    }
}

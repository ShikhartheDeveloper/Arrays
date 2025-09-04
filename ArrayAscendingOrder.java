public class ArrayAscendingOrder {

    public static void printArray(int[] arr){
        for(int i = 0 ; i < arr.length; i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }

    public static void sortArray(int[] arr){
         for(int i=0;i<arr.length-1;i++){
            for(int j=i+1;j<arr.length;j++){
                if(arr[i]>arr[j]){
                    int temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
            }
        }
    }
    public static void main(String[] args) {
        int [] arr = {5, 2, 8, 1, 4};
        // Print the original array with a method
        System.out.println("Original Array:");
        printArray(arr);

        // Sort the array in ascending order
       sortArray(arr);
       System.out.println("Sorted Array in Ascending Order:");
       
        // Print the sorted array with a method
       printArray(arr);
    }
    
}

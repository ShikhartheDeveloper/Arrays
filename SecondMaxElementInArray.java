public class SecondMaxElementInArray {
    public static void main(String[] args) {
        int arr[] = { 8,9,1,99,1,10,66,54,87,34,20};
        int max = Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++){
            if(max<arr[i]){
                max=arr[i];
            }
        }
        System.out.println("The maximum element in the array is: ");
        System.out.println(max);

        int secondMax = Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++){
            if(secondMax <arr[i] && arr[i]!=max){
                secondMax = arr[i];
            }
        }
        System.out.println("The second maximum element in the array is: ");
        System.out.println(secondMax);
    }
    
}

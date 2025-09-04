public class SmallestElementInArray {
    public static void main(String[] args) {
        int arr[] = {28,6,8,2,45,98,56};
        int min = Integer.MAX_VALUE;
        for(int i=0;i<arr.length;i++){
            if(min > arr[i]){
                min = arr[i];
            }
        }
        System.out.println(min);
    }
    
}

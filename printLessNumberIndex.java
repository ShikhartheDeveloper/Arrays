public class printLessNumberIndex {
    // This program prints the roll no which are index of the array , which are less than 35 marks of students okay
    public static void main(String[] args) {
        int arr[]={100,50,99,17,7,89,77,56,2};
        System.out.println("The roll numbers of students with marks less than 35 are:");
        for(int i=0;i<arr.length;i++){
            if(arr[i]<35){
                System.out.println(arr[i]+" marks of roll number   "+ i );
            }
        }
    }
    
}

public class TwoSumsInArray {
    public static int[] twoSum(int[]nums , int target){
        int n = nums.length;
        int[] ans = new int[2];
        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                if(nums[i]+nums[j]==target){
                    ans[0]=i;
                    ans[1]=j;
                    break;
                }
                
            }
        }
        return ans;
    }
    public static void main(String[] args) {
        int[] arr = {12,23,34,45,56};
        int target = 46;
        int res[] = twoSum(arr, target);
        if(res[0] != 0 || res[1] != 0) {
            System.out.println("Indices of the two numbers that add up to " + target + " are: " + res[0] + " and " + res[1]);
        } else {
            System.out.println("No two numbers found that add up to " + target);
        }

    }
    
}

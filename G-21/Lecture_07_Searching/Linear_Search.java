public class Linear_Search {
    public static int linear_search(int nums[],int target){
        int n = nums.length;
        for(int i=0; i<n; i++){
            if(nums[i] == target) return i;
        }
        return -1;
    }
    public static void main(String[] args) {
        int nums [] = {10,-1,0,5,6,9};
        int target = 6;
        int res = linear_search(nums, target);
        if(res != -1) System.out.println("Element found at index = "+res);
        else System.out.println("Element not found");
    }
} 
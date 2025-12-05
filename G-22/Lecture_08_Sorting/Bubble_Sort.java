public class Bubble_Sort {
    public static void bubble_sort(int nums[]){
        int n = nums.length;
        for(int i=0; i<n-1; i++){
            for(int j=0; j<n-i-1; j++){
                if(nums[j]>nums[j+1]){
                    int temp = nums[j];
                    nums[j] = nums[j+1];
                    nums[j+1] = temp;
                }
            }
        }}
    public static void main(String[] args) {
        int nums [] = {9,8,20,-1,0,5};
        bubble_sort(nums);
        for(int x : nums) System.out.print(x+" ");
    }
}

public class Selection_Sort {
    public static void selection_sort(int nums[]){
        int n = nums.length;
        for(int i=0; i<n-1; i++){
            int min_index = i;
            for(int j = i+1; j<n; j++){
                if(nums[min_index] > nums[j]) min_index = j;
            }
            int temp = nums[min_index];
            nums[min_index] = nums[i];
            nums[i] = temp;
        } }
    public static void main(String[] args) {
        int nums[] = {10,-1,9,8,11,2};
        selection_sort(nums);
        for(int x: nums) System.out.print(x+" ");
    }
}

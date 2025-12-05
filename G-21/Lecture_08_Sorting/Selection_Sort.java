public class Selection_Sort {
    public static void selection_sort(int nums[]){
        int n = nums.length;
        for(int i=0; i<n-1; i++){
            int min_Index = i;
            for(int j=i+1; j<n; j++){
                if(nums[min_Index]>nums[j]) min_Index = j;
            }
            int temp = nums[min_Index];
            nums[min_Index] = nums[i];
            nums[i] = temp;
        }}
    public static void main(String[] args) {
       int nums [] = {2,-1,3,5,0,4};
       selection_sort(nums);
       for(int x:nums) System.out.print(x+" ");   
    }
}

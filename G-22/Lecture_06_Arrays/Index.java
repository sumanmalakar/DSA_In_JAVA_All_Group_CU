public class Index {
    public static void main(String[] args) {
        int nums [] = {10,20,-5,0,8};
        
        for(int i=0; i<nums.length; i++){
            System.out.print(nums[i]+" ");
        }
             System.out.println();
             
        for(int x : nums) System.out.print(x+" ");
    }
}

public class Linear_search {
    public static int linear_search(int arr [],int target){
        int n = arr.length;
        for(int i=0; i<n; i++){
            if(arr[i] == target) return i;
        }
        return -1;
    }
    public static void main(String[] args) {
        int nums [] = {10,20,-1,0,5,6};
        int target = 0;
        int res =  linear_search(nums ,target);
        if(res != -1) System.out.println("Element found at index "+res);
        else System.out.println("Element not found ");
    }
}

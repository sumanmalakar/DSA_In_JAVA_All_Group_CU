public class Merge_Sort {
    public static void merge(int nums[],int left, int mid, int right){
        // size of array
        int n1 = mid - left + 1;
        int n2 = right - mid;

        // declare temp array
        int L[] = new int[n1];
        int R[] = new int[n2];

        // copy array element
        for(int i=0; i<n1; i++){
            L[i] = nums[left + i];
        }
        for(int j=0; j<n2; j++){
            R[j] = nums[mid + 1 + j];
        }

        // compare and merge 
        int i=0, j=0, k = left;
        while(i < n1 && j< n2){
            if(L[i] <= R[j]){
                nums[k++] = L[i++];
            }else {
                nums[k++] = R[j++];
            }  }

        // remaining elements
        while(i<n1) nums[k++] = L[i++];
        while (j<n2) nums[k++] = R[j++];
    }
    public static void merge_sort(int nums[], int left, int right){
        if(left < right){
            int mid = (left + right)/2;
            // left part
            merge_sort(nums, left, mid);
            // right part
            merge_sort(nums, mid + 1, right);
            // sort and merge
            merge(nums, left, mid, right);
        }
    }
    public static void main(String[] args) {
        int[] arr = {38, 27, 43, 3, 9, 82, 10};
        merge_sort(arr, 0, arr.length-1);
        for(int x : arr) System.out.print(x+" ");
       
    }
}

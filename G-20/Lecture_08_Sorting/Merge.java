class Merge{
    public static void merge_arr(int arr[], int left, int mid, int right){
        // size of both arr
        int n1 = mid-left+1;
        int n2 = right - mid;

        // declare temp arr
        int L[] = new int[n1];
        int R[] = new int[n2];

        // copy element
        for(int i=0; i<n1; i++){
            L[i] = arr[left+i];
        }
        for(int j=0; j<n2; j++){
            R[j] = arr[mid+1+j];
        }

        // sort and merge
        int i=0, j=0, k = left;
        while(i<n1 && j<n2){
            if(L[i] <= R[j]){
              arr[k++] = L[i++];
            }else{
                arr[k++] = R[j++];
            }
        }

        // remaining element 
        while(i<n1) arr[k++] = L[i++];
        while(j<n2) arr[k++] = R[j++];
    }
    public static void merge_sort(int arr[],int left,int right){
        if(left<right){
            int mid = (left + right)/2;

            // left part
            merge_sort(arr, left, mid);
            // right part
            merge_sort(arr, mid+1, right);
            // sort and merge both part
            merge_arr(arr, left, mid, right);
        }
    }
   public static void main(String [] args){
       int nums [] = {100,5,3,4,1,2,-1,0,-45};
    //  insertion_sort(nums);
    merge_sort(nums,0,nums.length-1);
     for(int x:nums) System.out.print(x+" ");  
   }
}
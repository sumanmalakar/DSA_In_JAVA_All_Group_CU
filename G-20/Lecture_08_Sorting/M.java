public class M {
    public static void merge(int nums[], int left, int mid, int right){
    int n1 = mid-left+1;
    int n2 = right - mid;

    int L[] = new int[n1];
    int R[] = new int[n2];

    for(int i=0; i<n1; i++){
        L[i] = nums[left+i];    
    }
    for(int j=0; j<n2; j++){
        R[j] = nums[mid+1+j];
    }   
int i=0, j=0, k=left;
while(i<n1 && j<n2){
    if(L[i] <= R[j]){
        nums[k++] = L[i++];
        
    }
    public static void merge_sort(int nums[],int left, int right){
        if(left<right){
            int mid = (left+right) /2;
            merge_sort(nums,left,mid);
            merge_sort(nums,mid+1,right);

            merge(nums,left, mid, right);
        }
    }
    public static void main(String[] args) {
        int nums [] = {5,3,4,1,2};
        for(int x:nums) System.out.print(x+" ");
    }   
}

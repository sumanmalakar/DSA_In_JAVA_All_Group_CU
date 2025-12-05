public class Binary_Search {
    public static int binary_serach(int arr[],int target){
        int s = 0, e = arr.length - 1;
        while (s<e) {
            int mid = (s+e)/2;
            if(arr[mid] == target) return mid;
            else if(arr[mid] > target) e = mid - 1;
            else s = mid + 1;
        }
        return -1;
    }   
     public static void main(String[] args) {
     int arr[] = {10,20,30,40,50,60,70,80,90,100,120}; int target = 100;
     int res = binary_serach(arr,target);
      if(res != -1) System.out.println("Element found at index = "+res);
      else System.out.println("Element not found");
    }
}

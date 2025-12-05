import java.util.Scanner;
public class Array_Input {
   public static int max_element(int arr[]){
    int max = arr[0];
    for(int x: arr){
        if(x > max) max = x;
    }
    return max;
   }

   public static void reverse(int arr[]){
    int s = 0, e = arr.length - 1;
    while (s<e) {
        int temp = arr[s];
        arr[s] = arr[e];
        arr[e] = temp;
        s++; e--;
    }}
    public static void main(String[] args) {
         int arr [] = {10,-2,20,30,5};
         System.out.println("Before reverse");
         for(int x : arr) System.out.print(x+" ");
         reverse(arr);
         System.out.println("\nAfter reverse");
         for(int x : arr) System.out.print(x+" ");



        // Scanner sc = new Scanner(System.in);
        // System.out.println("Enter the length of array");
        // int n = sc.nextInt();
        // int nums[] = new int[n];
        // System.out.println("Enter the array elements");
        // for (int i = 0; i < n; i++) {
        //     nums[i] = sc.nextInt();
        // }
        // System.out.println("Array elements are :- ");
        // for (int elements : nums) System.out.print(elements + " ");
    }
}

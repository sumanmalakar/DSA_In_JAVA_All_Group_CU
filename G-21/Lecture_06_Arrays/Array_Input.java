import java.util.Scanner;
public class Array_Input {
    public static int max_num(int arr[]){
        int max = arr[0];

        for(int i=1; i<arr.length; i++){
            if(max<arr[i]) max = arr[i];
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
        }
    }
    public static void main(String[] args) {
        int nums [] = {10,20,-5,0,30,-8};
        System.out.println("Before Reverse ");
        for(int x : nums) System.out.print(x+" ");
        reverse(nums);
        System.out.println("\nAfter Reverse ");
        for(int x : nums) System.out.print(x+" ");










        // Scanner sc = new Scanner(System.in);
        // System.out.println("Enter the length of array");
        // int n = sc.nextInt();

        // int nums [] = new int[n];

        // System.out.println("Enter the elements of array");
        // for(int i=0; i<n; i++){
        //     nums[i] = sc.nextInt();
        // }
        // sc.close();
        // System.out.println("Array Element are :- ");
        // for(int x : nums) System.out.print(x+" ");
    }
}

import java.util.Scanner;
public class Array_Input {

    public static void reverse(int arr[]){
        int s = 0;
        int e = arr.length - 1;
        while (s<e) {
          int temp = arr[s];
          arr[s] = arr[e];
          arr[e] = temp;
          s++; e--;
        }  }
    public static void main(String[] args) {
        int nums [] = {10,30,-1,40,-5};
        System.out.println("Before reverse");
        for(int num : nums) System.out.print(num+" ");
        System.out.println("\n After reverse");
        reverse(nums);
        for(int num : nums) System.out.print(num+" ");



    //    Scanner sc = new Scanner(System.in);
    //    System.out.println("Enter the lenght of array");

    //    int length = sc.nextInt();
    //    int nums [] = new int[length];

    //    for(int i=0; i<length; i++){
    //      System.out.println("Enter the "+(i+1)+" element ");
    //      nums[i] = sc.nextInt();
    //    }
    //    sc.close();

    //    System.out.println("Array element are :- ");
    //    for(int element : nums){
    //     System.out.println(element+" ");
    //    }
    }
}

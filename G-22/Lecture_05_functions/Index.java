import java.util.Scanner;
public class Index {
    public static void print(){
        System.out.println("This is print function");
    }
    public static int sum(int a, int b){
        return a+b;}
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the first number");
        int a = sc.nextInt();
        System.out.println("Enter the second number");
        int b = sc.nextInt();
        int res = sum(a, b);
        System.out.println("Sum = "+res);


        // System.out.println("Function");
        // print();
    }
}

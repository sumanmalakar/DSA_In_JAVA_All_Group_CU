import java.util.Scanner;
public class Index {
    public static void print() {
        System.out.println("This is a void function");
    }

    public static int sum(int a, int b) {
        return a + b;
    }

    public static boolean isPrime(int n) {
        if (n < 2) return false;
        for (int i = 2; i < n; i++) {
            if (n % i == 0) return false;
        }
        return true;
    }

    public static int count_digit(int n){
        int count = 0;
        while (n!=0) {
            count++;
            n = n/10;
        }
        return count;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number");
        int n = sc.nextInt();
        sc.close();
        System.out.println("Number of digits = "+count_digit(n));


        
        // boolean res = isPrime(n);
        // if(res) System.out.println("Prime Number");
        // else System.out.println("Non Prime");







        // System.out.println("Functions");
        // print();
        // int result = sum(10, 20);
        // System.out.println("Sum = " + result);
    }
}

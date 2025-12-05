import java.util.Scanner;
public class Prime {
    public static boolean isPrime(int n){
        if(n<2) return false;
        for(int i=2; i<n; i++){
            if(n%i == 0) return false;
        }
        return true;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number ");
        int n = sc.nextInt();
        boolean res = isPrime(n);
        if(res) System.out.println("Prime Number");
        else System.out.println("Non Prime");
    }
}

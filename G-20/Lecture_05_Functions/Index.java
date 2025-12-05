
public class Index {
    public static void print(){
        System.out.println("This is a print function");
    }
    public static int sum(int a, int b){
        return a+b;
    }
    public static boolean prime(int n){
        if(n<2) return false;
        for(int i=2; i<n; i++){
            if(n%i == 0) {
                return false;
            }}
        return true;
    }
    public static void main(String[] args) {
        int n = 19;
       boolean res = prime(n);
       if(res) System.out.println("Given number is prime");
       else System.out.println("Non Prime");





        // System.out.println("Function");
        // print();
        // int result = sum(10, 20);
        // System.out.println("Sum = "+result);
    }
}

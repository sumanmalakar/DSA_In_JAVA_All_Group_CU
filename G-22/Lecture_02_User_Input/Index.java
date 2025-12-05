import java.util.Scanner;
public class Index {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the first number ");
        int a = sc.nextInt();

        System.out.println("Enter the second number");
        int b = sc.nextInt();

        sc.nextLine();

        System.out.println("Enter your name ");
        String str = sc.nextLine();

        // int f = sc.nextFloat();
        // String str = sc.nextLine();
        // boolean flg = sc.hasNextBoolean();
        System.out.println("Your name = "+str);
        System.out.println("The sum of "+a+" and "+b+" "+(a+b));
    }
    
}

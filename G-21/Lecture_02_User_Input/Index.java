import java.util.Scanner;

public class Index {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the first number");
        int a = sc.nextInt();

        System.out.println("Enter the second number");
        int b = sc.nextInt();

        // float f = sc.nextFloat();
        sc.nextLine();
        System.out.println("Enter your name");
        String str = sc.nextLine();

        System.out.println("Sum of " + a + " and " + b + " = " + (a + b));
        System.out.println("Name = " + str);
    }
}

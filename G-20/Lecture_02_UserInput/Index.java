import java.util.Scanner;
public class Index {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
       // integer varible input
       System.out.println("Enter the Integer number");
       int a = sc.nextInt();
       System.out.println("Enter the Integer number");
       int b = sc.nextInt();

    //    float f = sc.nextFloat();
    //    boolean flag = sc.nextBoolean();
    //    String str = sc.nextLine();

       System.out.println("Sum of "+a+" and "+b+" = "+(a+b));

        sc.close();
    }
    
}

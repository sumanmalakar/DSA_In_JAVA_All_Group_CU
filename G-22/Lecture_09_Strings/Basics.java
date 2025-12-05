public class Basics {
    public static void main(String[] args) {
        // String str = "Java Programming..!";
        // System.out.println(str);
        // System.out.println("String length = "+str.length());
        // System.out.println("Char at 2nd position = "+str.charAt(2));
        // String subStr = str.substring(0,6);
        // System.out.println("substring from 0 to 6 = "+ subStr);
        
        // String str = "React.Js is the Best Frontend Framework";
        // System.out.println("Before upperCase = "+str);
        // System.out.println("To UpperCase = "+str.toUpperCase());
        // System.out.println("After upperCase = "+str);

        String company = "Facebook,Amazon,Netflix,Google";
        String res[] = company.split(",");

        for(String x : res) System.out.println(x);
    }
}

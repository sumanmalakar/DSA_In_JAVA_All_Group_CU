public class Basics {
    public static void main(String[] args) {
        // String str = "Java Programming..!";
        // System.out.println(str);
        // System.out.println("Length of String "+str.length());
        
        // char ch = str.charAt(2);

        // System.out.println("Character at 2nd Index ="+ch);

        // String subStr = str.substring(0,6);

        // System.out.println("SubStr from 0 to 6 = "+subStr);

        String str = "React.Js is the Best Frontend Framework";

        // System.out.println("Before UpperCase = "+str);
        // System.out.println(str.toUpperCase());
        // System.out.println(str.toLowerCase());
        // System.out.println("After UpperCase = "+str);

        String company = "Amazon,Google,Microsoft,Apple";
        String res[] = company.split(",");

        for(String x : res) System.out.print(x+" ");
    }
}

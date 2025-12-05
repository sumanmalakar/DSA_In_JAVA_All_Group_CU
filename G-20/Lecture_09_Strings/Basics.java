public class Basics {
    public static void main(String [] args){
        String str = "Java Programming..!";
        System.out.println(str);
        System.out.println("String length = "+str.length());
        System.out.println("Character at positon 2 = "+str.charAt(2));
        System.out.println("Substring from 2 to 4 = "+str.substring(2,4));

        System.out.println("Before Upper Case = "+str);
        System.out.println("UpperCase = "+str.toUpperCase());
        System.out.println("After Upper Case = "+str);

        String compamy = "Amazon Google Microsoft Apple";
        String [] res = compamy.split(" ");
         for(String r : res) System.out.print(r+" ");

        // System.out.println(res);
    }
}

// import java.lang.*;
public class String_Builder {
    public static void main(String[] args) {
        String str = "Java";
        StringBuilder sb = new StringBuilder(str);
        
        System.out.println(sb);
        System.out.println(sb.append(" Programming"));
        System.out.println(sb.insert(16, " Class"));
        System.out.println(sb.replace(0,4,"Python"));
        System.out.println(sb.delete(0,7));
        System.out.println(sb.reverse());
        System.out.println(sb.charAt(1));
    }
}

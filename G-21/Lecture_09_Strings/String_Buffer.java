public class String_Buffer {
    public static void main(String[] args) {
        StringBuffer sb = new StringBuffer("Java ");
        System.out.println(sb.append(" Programming"));
        System.out.println(sb.insert(5,"Advance"));
        System.out.println(sb.replace(0, 5, "Python "));
        System.out.println(sb.charAt(0));
        System.out.println(sb.substring(0,6));
    }
}

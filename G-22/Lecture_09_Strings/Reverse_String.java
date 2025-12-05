
public class Reverse_String {
    public static String reverse(String str){
        char ch[] = str.toCharArray();
        int s = 0, e = ch.length - 1;
        while (s<e) {
            char temp = ch[s];
            ch[s] = ch[e];
            ch[e] = temp;
            s++; e--;
        }
        return new String(ch);
    }
        public static void main(String[] args) {
        String str = "java programming";
        String res = reverse(str);
        System.out.println(res);
    }
    
}

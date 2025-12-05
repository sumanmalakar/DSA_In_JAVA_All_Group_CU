public class Character_Count {
    public static void main(String[] args) {
        String str = "aaabbcdd";
        // StringBuilder sb = new StringBuilder();
        java.lang.StringBuilder sb = new java.lang.StringBuilder();

        int count = 1;
        for(int i=0; i<str.length(); i++){
            if(i<str.length()-1 && str.charAt(i) == str.charAt(i+1)){
                count++;
            }else{
                sb.append(str.charAt(i)).append(count);
                count = 1;
            }
        }
        System.out.println("Result = "+sb);
    }
}

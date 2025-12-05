public class Index {
    public static void main(String[] args) {
        int [] arr = {10,20,30,40};

        // printing the array element;
        for(int i=0; i<arr.length; i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();

        for(int element:arr){
            System.out.print(element+" ");
        }
    }
}

class Stack{
    int arr[];
    int capacity;
    int top;

    // constructor
    Stack(int size){
        arr = new int[size];
        capacity = size;
        top = -1;
    }
    // insert Element
    void push(int element){
        if(top == capacity - 1){
            System.out.println("Stack Overflow");
            return;
        }
        arr[++top] = element;
        // System.out.println("Element Inserted...");
    }

    // traversing the stack
    void print(){
        for(int i=0; i<=top; i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }
    // remove element
    void pop(){
        if(top == -1) {
            System.out.println("Stack is empty");
        }
        top--;
    }
    // peek/top
    int peek(){
        if(top == -1){
            System.out.println("Stack is empty");
            return -1;
        }
        return arr[top];
    }

}

public class Index {
    static void reverse(int nums []){
        Stack st = new Stack(nums.length);
        for(int x : nums){
            st.push(x);
        }
        for(int i=0; i<nums.length; i++){
            nums[i] = st.peek();
            st.pop();
        }
    }
   
    public static void main(String[] args) {
       int arr[] = {10,20,30,40,50};
       System.out.println("Before reverse ");
       for(int x : arr) System.out.print(x+" ");
       System.out.println("\nAfter reverse ");
       reverse(arr);
       for(int x : arr) System.out.print(x+" ");



    }
    
}

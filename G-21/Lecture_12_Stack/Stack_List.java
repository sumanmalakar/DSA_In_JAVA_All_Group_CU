class Node{
    int data;
    Node next;
    Node(int data){
        this.data = data;
        this.next = null;
    }
}
public class Stack_List {
    Node top = null;
    // insert element
    void push(int x){
        Node newNode = new Node(x);
        newNode.next = top;
        top = newNode;
        System.out.println(x+" Inserted");
    }
    // remove element
    int pop(){
        if(top == null){
            System.out.println("Stack is empty"); return -1;
        }
        int val = top.data;
        top = top.next;
        return val;
    }
    // peek
    int peek(){
         if(top == null){
            System.out.println("Stack is empty"); return -1;
        }
        return top.data;
    }
    // void print
    void print(){
         if(top == null){
            System.out.println("Stack is empty"); 
        }
        Node temp = top;
        while(temp != null){
            System.out.print(temp.data+" ");
            temp =temp.next;
        }
        System.out.println();
    }
    // main
    public static void main(String[] args) {
        Stack_List st = new Stack_List();
        st.push(10);
        st.push(20);
        st.push(30);
        st.push(40);
        st.print();
        int pop = st.pop();
        System.out.println(pop);
        st.print();
        int top = st.peek();
        System.out.println("Peek element = "+top);
        st.print();

    }
}

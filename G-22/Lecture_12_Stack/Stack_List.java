class Node{
    int data;
    Node next;
    Node(int d){
        this.data = d;
        this.next = null;
    }
}
public class Stack_List {
    Node top = null;
    // insert
    void push(int x){
        Node newNode = new Node(x);
        newNode.next = top;
        top = newNode;
        System.out.println(x+" Inserted ");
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
    // top most element
    int peek(){
         if(top == null){
            System.out.println("Stack is empty"); return -1;
        }
        return top.data;
    }
    // stack traverse
    void print(){
        if(top == null){
            System.out.println("Stack is empty"); return;
        }
        Node temp = top;
        while (temp!= null) {
            System.out.print(temp.data+" ");
            temp = temp.next;
        }
        System.out.println();
    }
    public static void main(String[] args) {
        Stack_List st = new Stack_List();
        st.push(10);
        st.push(20);
        st.push(30);
        st.push(40);
        st.print();
        int pop = st.pop();
        System.out.println("Pop Element = " + pop);
        st.print();
        int peek = st.peek();
        System.out.println("Peek Element = "+peek);
    }
}

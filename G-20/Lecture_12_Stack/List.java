class Node{
    int data;
    Node next;
    Node(int d){
        this.data = d;
        this.next = null;
    }
}
public class List {
    Node top;
    // insert Element
    void push(int data){
        Node newNode = new Node(data);
        newNode.next = top;
        top = newNode;
        System.out.println(data+" Inserted");
    }
    // remove elements
    int pop(){
        if(top == null){
            System.out.println("Stack is Empty");
            return -1;
        }
        int result = top.data;
        top = top.next;
        return result;
    }
    // peek element()
    int peek(){
        if(top == null){
            System.out.println("Stack is empty");
            return -1;
        }
        return top.data;
    }
    // traverse
    void print(){
        if(top == null) {
            System.out.println("Stack is empty");
            return;
        }
        Node temp = top;
        while (temp != null) {
            System.out.print(temp.data+" ");
            temp = temp.next;
        }
        System.out.println();
    }

    // main function
    public static void main(String[] args) {
        List ls = new List();
        ls.push(10);
        ls.push(20);
        ls.push(30);
        ls.print();
        int res =  ls.pop();
        System.out.println(res);
        ls.print();
        int top = ls.peek();
        System.out.println(top);
    }
}

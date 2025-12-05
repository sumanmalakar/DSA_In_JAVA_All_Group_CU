class Node{
    int data;
    Node next;
    Node(int d){
        this.data = d;
        this.next = null;
    }
}
public class Queue_List {
    Node front = null;
    Node rear = null;

    // insert
    void enqueue(int x){
        Node newNode = new Node(x);
        if(rear == null){
            rear = front = newNode; return;
        }
        rear.next = newNode;
        rear = newNode;
    }

    // print
    void print(){
        if(rear == null){
            System.out.println("Queue is empty"); return;
        }
        Node temp = front;
        while (temp != null) {
            System.out.print(temp.data+" ");
            temp = temp.next;
        }
        System.out.println();
    }

    // remove
    int dequeue(){
        if(rear == null){
            System.out.println("Queue is empty"); return -1;
        }
        int val = front.data;
        front = front.next;
        return val;
    }
    // peek
    public static void main(String[] args) {
        Queue_List q = new Queue_List();
        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);
        q.enqueue(40);
        q.print();
        System.out.println(q.dequeue());
        q.print();

    }
}

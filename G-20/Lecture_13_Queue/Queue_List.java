class Node{
    int data;
    Node next;
    Node(int data){
        this.data = data;
        this.next = null;
    }
}
public class Queue_List {
    Node front = null;
    Node rear = null;
    // insert element into the queue
    void enqueue(int data){
        Node newNode = new Node(data);
        if(rear == null){
            front = rear = newNode; return;
        }
        rear.next = newNode;
        rear = newNode;
    }
    
    // print queue
    void print(){
        if(rear == null){
            System.out.println("Queue is empty");return;
        }
        Node temp = front;
        while (temp != null) {
            System.out.print(temp.data+" ");
            temp = temp.next;
        }
        System.out.println();
    }
    // remove element
    int dequeue(){
        if(rear == null){
            System.out.println("Queue is empty"); return -1;
        }
        int val = front.data;
        front = front.next;
        return val;
    }

    public static void main(String[] args) {
        Queue_List q = new Queue_List();
        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);
        q.print();
        int dequeue = q.dequeue();
        System.out.println(dequeue);
        q.print();

    }
}

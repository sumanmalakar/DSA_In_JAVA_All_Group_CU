class Node{
    int data;
    Node next;
    Node(int data){
        this.data = data;
        this.next = null;
    }
}
public class Index {
    Node front = null;
    Node rear = null;

    void enqueue(int x){
     Node newNode = new Node(x);
     if(rear == null){
        front = rear = newNode;
        return;
     }
     rear.next = newNode;
     rear = newNode;
    }

    void print(){
        Node temp = front;
        while (temp != null) {
            System.out.print(temp.data+" ");
            temp = temp.next;
        }
        System.out.println(); 
    }

    int dequeue(){
        if(rear == null){
            System.out.println("Queue is empty"); return -1;
        }
        int val = front.data;
        front = front.next;
        return val;
    }

    public static void main(String[] args) {
        Index q = new Index();
        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);
        q.enqueue(40);
        q.print();
        System.out.println(q.dequeue());
        q.print();
    }
}

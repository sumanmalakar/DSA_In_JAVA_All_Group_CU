class Node{
    int data;
    Node next;
    Node(int data){
        this.data = data;
        this.next = null;
    }
}
public class Circular_List {
    Node head = null;
    Node tail = null;
    // insertData
    void insertData(int d){
        Node newNode = new Node(d);
        if(head == null){
            head = tail = newNode;
            newNode.next = head; return;
        }
        tail.next = newNode;
        tail = newNode;
        tail.next = head;
    }
    // printing
    void print(){
        Node temp = head;
        do{
            System.out.print(temp.data+" ->");
            temp = temp.next;
        }while(temp != head);
    }
    public static void main(String[] args) {
        Circular_List cl = new Circular_List();
        cl.insertData(10);
        cl.insertData(20);
        cl.insertData(30);
        cl.insertData(40);
        cl.print();
    }
}

class Node{
    int data;
    Node prev;
    Node next;
    Node(int data){
        this.data = data;
        this.prev = null;
        this.next = null;
    }
}
class DoublyList {
    Node head = null;
    Node tail = null;

    // insertAtHead
    void insertAtHead(int d){
        Node newNode = new Node(d);
        if(head == null) {
         head = tail = newNode;
         return;
        }
        newNode.next = head;
        head.prev = newNode;
        head = newNode;
    }

    // print_Forward
    void print_Forward(){
        Node temp = head;
        while(temp != null){
            System.out.print(temp.data+" -> ");
            temp = temp.next;
        }
        System.out.println();
    }
    // print_Backward
    void print_Backward(){
        Node temp = tail;
        while(temp != null){
            System.out.print(temp.data+" -> ");
            temp = temp.prev;
        }
        System.out.println();
    }
    // insertAtTail
    void insertAtTail(int data){
        Node newNode = new Node(data);
        if(tail == null){
           head = tail = newNode;
            return;
        }
        tail.next = newNode;
        newNode.prev = tail;
        tail = newNode;
    }}
public class DLL{
    public static void main(String [] args){
        DoublyList dll = new DoublyList();
        dll.insertAtTail(10);
        dll.insertAtTail(20);
        dll.insertAtTail(30);
        dll.print_Forward();
        // dll.print_Backward();
    }
}
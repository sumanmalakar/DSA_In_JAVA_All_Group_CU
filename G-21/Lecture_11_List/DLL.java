class Node{
    int data;
    Node prev;
    Node next;
    Node(int d){
        this.data = d;
        this.prev = null;
        this.next = null;
    }
}
public class DLL {
    Node head = null;
    Node tail = null;
    // insertAtHead
    void insertAtHead(int data){
        Node newNode = new Node(data);
        if(head == null){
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
            temp  = temp.next;
        }
        System.out.println();
    }
    // print_Backward
    void print_Backward(){
        Node temp = tail;
        while(temp != null){
            System.out.print(temp.data+" ->");
            temp = temp.prev;
        }
        System.out.println();
    }
    public static void main(String[] args) {
        DLL dl = new DLL();
        dl.insertAtHead(10);
        dl.insertAtHead(20);
        dl.insertAtHead(30);
        dl.print_Forward();
        dl.print_Backward();
    }
    // insertAtTail
    // print_Backward
}

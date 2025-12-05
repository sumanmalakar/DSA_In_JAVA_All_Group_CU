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
public class DLL {
    Node head = null;
    Node tail = null;

    // insertAtHead
    void insertAtHead(int data){
        Node newNode = new Node(data);
        if(head == null){
            head = tail = newNode; return;
        }
        newNode.next = head;
        head.prev = newNode;
        head = newNode;
    }
    // printForward
    void printForward(){
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data+" ->");
            temp = temp.next;
        }
        System.out.println();
    }
    // printBackward
    void printBackward(){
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
        dl.printForward();

    }
    // insertAtTail
}

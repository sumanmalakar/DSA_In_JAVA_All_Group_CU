class Node{
    int data;
    Node next;
    Node(int data){
        this.data = data;
        this.next = null;
    }}
public class CircularList {
    Node head = null;
    Node tail = null;
    // insertData
    void insertData(int value){
        Node newNode = new Node(value);
        if(head == null){
            head = tail = newNode;
            newNode.next = head; 
            return;
        }
        tail.next = newNode;
        tail = newNode;
        tail.next = head;
    }
    // printing
    void printing(){
        Node temp = head;
        do{
            System.out.print(temp.data+" -> ");
            temp = temp.next;
        }while(temp != head);
    }
    public static void main(String[] args) {
        CircularList cl = new CircularList();
        cl.insertData(10);
        cl.insertData(20);
        cl.insertData(30);
        cl.insertData(40);
        cl.printing();
    }
}

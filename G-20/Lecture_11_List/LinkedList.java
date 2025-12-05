class Node {
    int data;
    Node next;

    // constructor
    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

public class LinkedList {
    Node head = null;
    Node tail = null;

    // insertAtHead
    void insertAtHead(int value) {
        Node newNode = new Node(value);
        if (head == null) {
            head = tail = newNode;
            return;
        } else {
            newNode.next = head;
            head = newNode;
            return;
        }
    }

    // list printing
    void print() {
        if (head == null) {
            System.out.println("List is empty");
            return;
        }
        Node temp = head;
        while (temp != null) {
            if (temp.next == null) {
                System.out.print(temp.data);
            } else {
                System.out.print(temp.data + " -> ");
            }
            temp = temp.next;
        }
    }

    // Length of list
    int length_of_list(){
        if(head == null){
            System.out.println("List is empty");
            return 0;
        }
        Node temp = head;
        int count = 0;
        while (temp != null) {
            count++;
            temp = temp.next;
        }
        return count;
    }
    
     // insertAtTail
    void insertAtTail(int value){
        Node newNode = new Node(value);
        if(head == null){
            head = tail = newNode;
            return;
        }else{
            tail.next = newNode;
            tail = newNode;
            return;
        }}
    
    // insert at specific position
    void insertAtPosition(int position, int value){
        if(position <= 0){
            System.out.println("Invalid Position");
            return;
        }
        if(position == 1){
            insertAtHead(value); return;
        }
        Node newNode = new Node(value);
        Node temp = head;
        int i = 1;
        while (i<position-1 && temp != null) {
            temp = temp.next;
            i++;
        }
        newNode.next = temp.next;
        temp.next = newNode;
    }
        
    // delete head
    void delete_head(){
        if(head == null){
            System.out.println("List is already empty");
            return;
        }
        head = head.next;
    }
    
    // delete tail
    void delete_tail(){
        Node temp = head;
        while(temp.next != tail){
            temp = temp.next;
        }
        temp.next = null;
        tail = temp;
    }
    
    // delete at specific position 
    void delete_at_position(int position){
        if(position <= 0){
            System.out.println("Invalid Position");
            return;
        }
        if(position == 1){
            delete_head(); return;
        }
         Node temp = head;
        int i = 1;
        while (i<position-1 && temp.next != null) {
            temp = temp.next;
            i++;
        }
        temp.next = temp.next.next;
    }
    
    // main method
    public static void main(String[] args) {
        LinkedList l1 = new LinkedList();
        l1.insertAtHead(10);
        l1.insertAtTail(20);
        l1.insertAtTail(40);
        l1.insertAtPosition(2,30);
        l1.delete_at_position(2);
        // l1.delete_head();
        // l1.delete_tail();

        l1.print();
        int size = l1.length_of_list();
        System.out.println();
        System.out.println("Length of list = "+size);
    }
}

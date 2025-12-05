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

    // printing the list
    void print() {
        if (head == null) {
            System.out.println("List is empty..");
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

    // length of list
    int length_of_list(){
        Node temp = head;
        int count = 0;
        while(temp != null){
            count++;
            temp = temp.next;
        }
        return count;
    }
    
    // insert at tail
    void insertAtTail(int value){
        Node newNode = new Node(value);
        if(head == null){
            head = tail = newNode;
        }else{
            tail.next = newNode;
            tail = newNode;
        }
    }
    
    // insert at position
    void insert_at_position(int value, int position){
        if(position <=0){
            System.out.println("Invalid Position");
            return;
        }
        if(position == 1){
            insertAtHead(value);
            return;
        }
        Node newNode = new Node(value);
        Node temp = head;
        int i = 1;
        while (i< position - 1 && temp != null) {
            temp = temp.next; i++;
        }
        newNode.next = temp.next;
        temp.next = newNode;
    }
   
    // delete head 
    void deleteHead(){
        if(head == null){
            System.out.println("List is already empty!");
            return;
        }
        head = head.next;
    }

    // delete tail
    void deleteTail(){
        if(head == null) {
            System.out.println("List is empty");
            return;
        }
        Node temp = head;
        while (temp.next != tail) {
              temp = temp.next;            
        }
        temp.next = null;
        tail = temp;
    }
    
    // delete at position
     void delete_at_position(int position){
      if(position <=0){
            System.out.println("Invalid Position");
            return;
        }
        if(position == 1){
            deleteHead();
            return;
        }
         Node temp = head;
        int i = 1;
        while (i< position - 1 && temp.next != null) {
            temp = temp.next; i++;
        }
        temp.next = temp.next.next;

    }
    // main method
    public static void main(String[] args) {
        LinkedList l1 = new LinkedList();
        l1.insertAtHead(10);
        l1.insertAtTail(20);
        l1.insertAtTail(40);
        l1.insert_at_position(30, 2);
        l1.delete_at_position(3);
        // l1.deleteTail();
        // l1.deleteHead();
        l1.print();
        System.out.println("\n Length = "+l1.length_of_list());
    }

}

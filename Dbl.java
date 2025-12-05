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
public class Dbl {
    Node head;
    Node tail;

    public void insertAtBeginning(int d){
        Node newNode = new Node(d);

        if(head == null){
            head = tail = newNode;
            return;
        }

        newNode.next = head;
        head.prev = newNode;
        head = newNode;
    }

    public void printForward(){
      
        Node temp = head;
        while(temp != null){
            System.out.print(temp.data+" ");
            temp = temp.next;
        }
        System.out.println();
    }
    public void printBackWard(){
      
        Node temp = tail;
        while(temp != null){
            System.out.print(temp.data+" ");
            temp = temp.prev;
        }
        System.out.println();
    }
    
    public static void main(String[] args) {
        Dbl dll = new Dbl();

        dll.insertAtBeginning(10); 
        dll.insertAtBeginning(20); 
        dll.insertAtBeginning(30); 
        dll.insertAtBeginning(40); 
        dll.insertAtBeginning(50);
        
        dll.printForward();
        dll.printBackWard();
    }
}

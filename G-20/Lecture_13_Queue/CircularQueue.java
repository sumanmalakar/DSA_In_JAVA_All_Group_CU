public class CircularQueue {
    int arr[];
    int front;
    int rear;
    int n;

    CircularQueue(int size){
        arr = new int [size];
        front = rear = -1;
        n = size;
    }

    boolean isFull(){
        return (rear + 1)%n == front;
    }
    boolean isEmpty(){
        return front == -1;
    }

    void enqueue(int data){
        if(isFull()){
            System.out.println("Queue is full");
            return;
        }
        if(front == -1){
            front = 0;
        }
        rear = (rear + 1)%n;

        arr[rear] = data;

        System.out.println(data+" Inserted.. ");
    }

    void dequeue(){
        if(isEmpty()){
            System.out.println("Queue is empty");
            return;
        }
        if(rear == front){
            rear = front = -1;
            return;
        }
        front = (front + 1)%n;
    }
    void print(){
        if(isEmpty()) {
            System.out.println("Queue is Empty"); return;
        }
        int i = front;
        while (true) {
            System.out.print(arr[i]+" ");

            if(i == rear) break;

            i = (i+1)%n;
        }
        System.out.println();
    }

    int peek(){
        if(isEmpty()) {
            System.out.println("Queue is empty");
            return -1;
        }
        return arr[front];
    }

    public static void main(String[] args) {
        CircularQueue q = new CircularQueue(10);
        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);
        q.enqueue(40);
        q.enqueue(50);
        q.print();
        q.dequeue();
        q.print();
        System.out.println(q.peek());
    }
}

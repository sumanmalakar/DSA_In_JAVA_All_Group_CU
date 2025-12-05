public class De_Queue {
    int arr[];
    int front, rear, n;

    De_Queue(int size) {
        arr = new int[size];
        front = -1;
        rear = 0;
        n = size;
    }

    // queue is full or not
    boolean isFull() {
        return (front == 0 && rear == n - 1) || (front == rear + 1);
    }

    // queue is empty or not
    boolean isEmpty() {
        return front == -1;
    }

    // insertAtFront
    void insertAtFront(int key) {
        if (isFull()) {
            System.out.println("Queue is full ");
            return;
        }
        if (front == -1) {
            front = rear = 0;
        } else if (front == 0) {
            front = n - 1;
        } else {
            front = front - 1;
        }

        arr[front] = key;

        System.out.println(key + " Inserted");
    }

    // insertAtRear
    void insertAtRear(int key) {
        if (isFull()) {
            System.out.println("Queue is already full");
            return;
        }

        if (front == -1) {
            front = rear = 0;
        } else if (rear == n - 1) {
            rear = 0;
        } else {
            rear = rear + 1;
        }

        arr[rear] = key;
        System.out.println(key + " Inserted");

    }
    // printQueue
    void print(){
        if(isEmpty()) {
            System.out.println("Queue is empty"); return;
        }
        int i = front;
        while (true) {
            System.out.print(arr[i]+" ");
            if(i == rear) break;
            i = (i+1)%n;
        }
        System.out.println();
    }
        // removeFromFront
        void removeFromFront(){
            if(isEmpty()){
                System.out.println("Queue is already empty"); return;
            }
            if(front == rear){
                front = rear = -1;
            }else if(front == n-1){
                front = 0;
            }else{
                front++;
            }
        }
        // removeFromRear
        void removeFromRear(){
            if(isEmpty()){
                System.out.println("Queue is already empty"); return;
            }
            if(rear == front){
                rear = front = -1;
            }else if(rear == 0){
                rear = n - 1;
            }else{
                rear--;
            }
        }

    public static void main(String[] args) {
        De_Queue dq = new De_Queue(10);
        dq.insertAtFront(10);
        dq.insertAtFront(20);
        dq.insertAtRear(50);
        dq.insertAtRear(60);
        dq.print();
        dq.removeFromFront();
        dq.print();
        dq.removeFromRear();
        dq.print();
    }


}


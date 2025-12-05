
public class De_queueu {
    int arr[];
    int front, rear, n;

    De_queueu(int size) {
        arr = new int[size];
        front = -1;
        rear = 0;
        n = size;
    }

    boolean isFull() {
        return (front == 0 && rear == n - 1) || (front == rear + 1);
    }

    boolean isEmpty() {
        return front == -1;
    }

    // insertAtFront
    void insertAtFront(int key) {
        if (isFull()) {
            System.out.println("Queue is already full");
            return;
        }
        if (front == -1) {
            front = rear = 0;
        } else if (front == 0) {
            front = n - 1;
        } else {
            front--;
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
            rear++;
        }
        arr[front] = key;
        System.out.println(key + " Inserted");
    }

    // printQueue
    void print() {
        if (isEmpty()) {
            System.out.println("Queue is empty");
            return;
        }
        int i = front;
        while (true) {
            System.out.print(arr[i] + " ");
            if (i == rear)
                break;
            i = (i + 1) % n;
        }
        System.out.println();
    }

    // removeFromFront
    void removeFromFront() {
        if (isEmpty()) {
            System.out.println("Queue is already empty"); return;  }
        if (front == rear)
            front = rear = -1;
        else if (front == n - 1)
            front = 0;
        else
            front++;
    }
    // removeFromRear
    void removeFromRear(){
         if (isEmpty()) {
            System.out.println("Queue is already empty"); return;  }
         if (front == rear)
            front = rear = -1;
        else if(rear == 0) rear = n - 1;
        else rear--;    
    }

}

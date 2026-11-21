public class ArrayCircularQueue {

    int arr[];
    int front = -1;
    int rear = -1;
    int size;

    ArrayCircularQueue(int size) {
        this.size = size;
        arr = new int[size];
    }

    
    void enqueue(int x) {

        if ((rear + 1) % size == front) {
            System.out.println("Queue is full");
            return;
        }

        if (front == -1) {
            front = 0;
        }

        rear = (rear + 1) % size;
        arr[rear] = x;

        System.out.println("Enqueued: " + x);
    }

    
    int dequeue() {

        if (front == -1) {
            System.out.println("Queue is empty");
            return -1;
        }

        int removed = arr[front];

        if (front == rear) {
            front = -1;
            rear = -1;
        } else {
            front = (front + 1) % size;
        }

        return removed;
    }

    
    void display() {

        if (front == -1) {
            System.out.println("Queue is empty");
            return;
        }

        System.out.print("Queue elements: ");

        int i = front;

        while (true) {
            System.out.print(arr[i] + " ");

            if (i == rear) {
                break;
            }

            i = (i + 1) % size;
        }

        System.out.println();
    }

    public static void main(String[] args) {

        ArrayCircularQueue q = new ArrayCircularQueue(5);

        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);
        q.enqueue(40);
        q.enqueue(50);

        q.display();

        System.out.println("Dequeued: " + q.dequeue());
        System.out.println("Dequeued: " + q.dequeue());

        q.display();

        q.enqueue(60);
        q.enqueue(70);

        q.display();
    }
}
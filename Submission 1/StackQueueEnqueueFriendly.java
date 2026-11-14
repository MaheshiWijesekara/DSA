import java.util.Stack;

class StackQueueEnqueueFriendly {

    Stack<Integer> Main = new Stack<>();
    Stack<Integer> Aux = new Stack<>();

    
    void enqueue(int x) {
        Main.push(x);
        System.out.println("Enqueued: " + x);
    }

    
    int dequeue() {
        if (Main.isEmpty()) {
            System.out.println("Queue is empty");
            return -1;
        }

        while (Main.size() > 1) {
            Aux.push(Main.pop());
        }

        int removed = Main.pop();

        while (!Aux.isEmpty()) {
            Main.push(Aux.pop());
        }

        return removed;
    }

    
    void display() {
        if (Main.isEmpty()) {
            System.out.println("Queue is empty");
            return;
        }

        System.out.print("Queue elements: ");

        for (int i = Main.size() - 1; i >= 0; i--) {
            System.out.print(Main.get(i) + " ");
        }

        System.out.println();
    }

    public static void main(String[] args) {

        StackQueueEnqueueFriendly q = new StackQueueEnqueueFriendly();

        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);
        q.enqueue(40);
        q.enqueue(50);

        q.display();

        System.out.println("Dequeued: " + q.dequeue());

        System.out.print("After dequeuing ");
        q.display();
    }
}
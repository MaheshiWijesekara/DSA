import java.util.LinkedList;
import java.util.Queue;

public class QueueStackPushFriendly {

    Queue<Integer> pushQ = new LinkedList<>();
    Queue<Integer> popQ = new LinkedList<>();

    
    public void push(int x) {
        pushQ.add(x);
        System.out.println("Pushed: " + x);

    }

    
    public int pop() {
        if (pushQ.isEmpty()) {
            System.out.println("Stack is empty");
            return -1;
        }

        while (pushQ.size() > 1) {
            popQ.add(pushQ.remove());
        }

        int removed = pushQ.remove();

        Queue<Integer> temp = pushQ;
        pushQ = popQ;
        popQ = temp;

        return removed;
    }

    public void display() {
        if (pushQ.isEmpty()) {
            System.out.println("Stack is empty");
            return;
        }

        System.out.print("Stack elements:");

        for (int x : pushQ) {
            System.out.print(x + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {

        QueueStackPushFriendly stack = new QueueStackPushFriendly();

        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.push(40);
        stack.push(50);


        stack.display();

        System.out.print("After popping ");
        stack.display();
    }
}


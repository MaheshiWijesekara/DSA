import java.util.LinkedList;
import java.util.Queue;

public class QueueStackPopFriendly {

    Queue<Integer> popQ = new LinkedList<>();
    Queue<Integer> pushQ = new LinkedList<>();

    
    public void push(int x) {

        pushQ.add(x);

        while (!popQ.isEmpty()) {
            pushQ.add(popQ.remove());
        }

        Queue<Integer> temp = popQ;
        popQ = pushQ;
        pushQ = temp;

        System.out.println("Pushed: " + x);
    }

    
    public int pop() {

        if (popQ.isEmpty()) {
            System.out.println("Stack is empty");
            return -1;
        }

        return popQ.remove();
    }

    
    public void display() {

        if (popQ.isEmpty()) {
            System.out.println("Stack is empty");
            return;
        }

        System.out.print("Stack elements:");

        for (int x : popQ) {
            System.out.print(x + " ");
        }

        System.out.println();
    }

    public static void main(String[] args) {

        QueueStackPopFriendly stack = new QueueStackPopFriendly();

        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.push(40);
        stack.push(50);

        stack.display();

        System.out.println("Popped: " + stack.pop());

        System.out.print("After popping ");
        stack.display();
    }
}

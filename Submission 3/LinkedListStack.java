
public class LinkedListStack {

    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    Node top = null;
    int size = 0;

    void push(int data) {
        Node newNode = new Node(data);

        newNode.next = top;
        top = newNode;

        size++;
    }

    void pop() {
        if (top == null) {
            System.out.println("stack is empty");
            return;
        }

        top = top.next;
        size--;
    }

    void peek() {
        if (top == null) {
            System.out.println("stack is empty");
            return;
        }

        System.out.println("top element: " + top.data);
        System.out.println(" ");
    }

    void display() {
        if (top == null) {
            System.out.println("stack is empty");
            return;
        }

        Node temp = top;

        while (temp != null) {
            System.out.println(temp.data);
            temp = temp.next;
        }
    }

    int Size() {
        return size;
    }

    public static void main(String[] args) {

        LinkedListStack stack = new LinkedListStack();

        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.push(40);
        stack.push(50);

        System.out.println("Stack:");
        stack.display();
        System.out.println(" ");

        stack.peek();
        System.out.println("Size of the stack: " + stack.Size());
        System.out.println(" ");

        stack.pop();
        System.out.println("After pop:");
        stack.display();
        System.out.println(" ");

        System.out.println("Size of the stack: " + stack.Size());
    }
}

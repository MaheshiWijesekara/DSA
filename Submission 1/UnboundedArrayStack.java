import java.util.ArrayList;

class UnboundedArrayStack {

    ArrayList<Integer> arr = new ArrayList<>();

    
    public void push(int x) {
        arr.add(x);
        System.out.println("Pushed: " + x);
    }

    public int pop() {

        if (arr.isEmpty()) {
            System.out.println("Stack underflow");
            return -1;
        }

        int val = arr.get(arr.size() - 1);
        arr.remove(arr.size() - 1);
        return val;

        
    }

    
    public int peek() {
        if (arr.isEmpty()) {
            System.out.println("Stack is empty");
            return -1;
        }

        return arr.get(arr.size() - 1);
    }

    
    public boolean isEmpty() {
        return arr.isEmpty();
    }

    
    public int size() {
        return arr.size();
    }

    
    public void display() {
        if (arr.isEmpty()) {
            System.out.println("Stack is empty");
            return;
        }

        System.out.println("Stack elements: " + arr);
    }

    public static void main(String[] args) {

        UnboundedArrayStack stack = new UnboundedArrayStack();

        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.push(40);
        stack.push(50);


        stack.display();

        System.out.println("Popped: " + stack.pop());
        System.out.println("Top element: " + stack.peek());
        System.out.println("Is stack empty: " + stack.isEmpty());
        System.out.println("Current size: " + stack.size());
        System.out.print("After popping ");
        stack.display();
    }
}

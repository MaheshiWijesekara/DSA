
public class CircularDoublyLinkedList {

    static class Node {
        int data;
        Node prev;
        Node next;

        Node(int data) {
            this.data = data;
            this.prev = null;
            this.next = null;
        }
    }

    Node head = null;

    void insertFirst(int data) {
        Node newNode = new Node(data);

        if (head == null) {
            head = newNode;
            newNode.next = newNode;
            newNode.prev = newNode;
            return;
        }

        Node last = head.prev;

        newNode.next = head;
        newNode.prev = last;

        last.next = newNode;
        head.prev = newNode;

        head = newNode;
    }

    void insertLast(int data) {
        Node newNode = new Node(data);

        if (head == null) {
            head = newNode;
            newNode.next = newNode;
            newNode.prev = newNode;
            return;
        }

        Node last = head.prev;

        newNode.next = head;
        newNode.prev = last;

        last.next = newNode;
        head.prev = newNode;
    }

    void insertAtPosition(int data, int pos) {
        if (pos < 0) {
            System.out.println("invalid position");
            return;
        }

        if (pos == 0) {
            insertFirst(data);
            return;
        }

        Node temp = head;

        for (int i = 0; i < pos - 1 && temp != head.prev; i++) {
            temp = temp.next;
        }

        if (temp == head.prev && pos > 0) {
            if (pos == getSize()) {
                insertLast(data);
                return;
            }
        } else if (temp == null) {
            System.out.println("invalid position");
            return;
        }

        if (pos >= getSize()) {
            System.out.println("invalid position");
            return;
        }

        Node newNode = new Node(data);

        newNode.next = temp.next;
        newNode.prev = temp;

        temp.next.prev = newNode;
        temp.next = newNode;
    }

    void insertAfter(int key, int data) {
        if (head == null) {
            System.out.println("key not found");
            return;
        }

        Node temp = head;

        do {
            if (temp.data == key) {
                Node newNode = new Node(data);

                newNode.next = temp.next;
                newNode.prev = temp;

                temp.next.prev = newNode;
                temp.next = newNode;
                return;
            }

            temp = temp.next;

        } while (temp != head);

        System.out.println("key not found");
    }

    void insertBefore(int key, int data) {
        if (head == null) {
            System.out.println("key not found");
            return;
        }

        Node temp = head;

        do {
            if (temp.data == key) {
                Node newNode = new Node(data);

                newNode.prev = temp.prev;
                newNode.next = temp;

                temp.prev.next = newNode;
                temp.prev = newNode;

                if (temp == head) {
                    head = newNode;
                }

                return;
            }

            temp = temp.next;

        } while (temp != head);

        System.out.println("key not found");
    }

    void deleteFirst() {
        if (head == null) {
            System.out.println("list is empty");
            return;
        }

        if (head.next == head) {
            head = null;
            return;
        }

        Node last = head.prev;

        head = head.next;

        head.prev = last;
        last.next = head;
    }

    void deleteLast() {
        if (head == null) {
            System.out.println("list is empty");
            return;
        }

        if (head.next == head) {
            head = null;
            return;
        }

        Node last = head.prev;
        Node secondLast = last.prev;

        secondLast.next = head;
        head.prev = secondLast;
    }

    void deleteAtPosition(int pos) {
        if (head == null) {
            System.out.println("list is empty");
            return;
        }

        if (pos < 0 || pos >= getSize()) {
            System.out.println("invalid position");
            return;
        }

        if (pos == 0) {
            deleteFirst();
            return;
        }

        Node temp = head;

        for (int i = 0; i < pos; i++) {
            temp = temp.next;
        }

        temp.prev.next = temp.next;
        temp.next.prev = temp.prev;
    }

    void deleteByValue(int key) {
        if (head == null) {
            System.out.println("list is empty");
            return;
        }

        Node temp = head;

        do {
            if (temp.data == key) {

                if (temp == head) {
                    deleteFirst();
                    return;
                }

                if (temp == head.prev) {
                    deleteLast();
                    return;
                }

                temp.prev.next = temp.next;
                temp.next.prev = temp.prev;
                return;
            }

            temp = temp.next;

        } while (temp != head);

        System.out.println("key not found");
    }

    int getSize() {
        if (head == null) {
            return 0;
        }

        int count = 0;
        Node temp = head;

        do {
            count++;
            temp = temp.next;
        } while (temp != head);

        return count;
    }

    void display() {
        if (head == null) {
            System.out.println("list is empty");
            return;
        }

        Node temp = head;

        do {
            System.out.print(temp.data + " <-> ");
            temp = temp.next;
        } while (temp != head);

        System.out.println("(back to head)");
    }

    public static void main(String[] args) {

        CircularDoublyLinkedList list =
                new CircularDoublyLinkedList();

        list.insertFirst(10);
        list.insertFirst(20);
        list.insertFirst(30);
        list.insertLast(40);
        list.insertLast(50);

        System.out.println("Linked list:");
        list.display();
        System.out.println(" ");

        list.insertAtPosition(25, 1);
        System.out.println("Insert At Position:");
        list.display();
        System.out.println(" ");

        list.insertAfter(40, 45);
        System.out.println("Insert After:");
        list.display();
        System.out.println(" ");

        list.insertBefore(10, 15);
        System.out.println("Insert Before:");
        list.display();
        System.out.println(" ");

        list.deleteFirst();
        System.out.println("Delete First:");
        list.display();
        System.out.println(" ");

        list.deleteLast();
        System.out.println("Delete Last:");
        list.display();
        System.out.println(" ");

        list.deleteAtPosition(1);
        System.out.println("Delete At Position:");
        list.display();
        System.out.println(" ");

        list.deleteByValue(10);
        System.out.println("Delete By Value:");
        list.display();
        System.out.println(" ");
    }
}

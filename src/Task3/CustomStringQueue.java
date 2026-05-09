package Task3;

public class CustomStringQueue {
    private class Node {
        String data;
        Node next;
        public Node(String data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node head;
    private Node tail;

    public CustomStringQueue() {
        this.head = null;
        this.tail = null;
    }

    public void enqueue(String item) {
        Node newNode = new Node(item);
        if (tail != null) {
            tail.next = newNode;
        }
        tail = newNode;
        if (head == null) {
            head = tail;
        }
    }

    public String dequeue() {
        if (isEmpty()) {
            return null;
        }
        String data = head.data;
        head = head.next;
        if (head == null) {
            tail = null;
        }
        return data;
    }

    public boolean isEmpty() {
        return head == null;
    }
}
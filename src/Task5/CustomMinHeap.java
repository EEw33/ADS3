package Task5;

public class CustomMinHeap {
    private PathNode[] heap;
    private int size;
    private int capacity;

    public CustomMinHeap(int capacity) {
        this.capacity = capacity;
        this.size = 0;
        this.heap = new PathNode[capacity];
    }

    private int parent(int i) { return (i - 1) / 2; }
    private int leftChild(int i) { return (2 * i) + 1; }
    private int rightChild(int i) { return (2 * i) + 2; }

    public void insert(PathNode node) {
        if (size == capacity) return;

        int current = size;
        heap[size++] = node;

        while (current != 0 && heap[current].getDistance() < heap[parent(current)].getDistance()) {
            swap(current, parent(current));
            current = parent(current);
        }
    }

    public PathNode extractMin() {
        if (size <= 0) return null;
        if (size == 1) return heap[--size];

        PathNode root = heap[0];
        heap[0] = heap[size - 1];
        size--;
        minHeapify(0);

        return root;
    }

    private void minHeapify(int i) {
        int left = leftChild(i);
        int right = rightChild(i);
        int smallest = i;

        if (left < size && heap[left].getDistance() < heap[smallest].getDistance())
            smallest = left;

        if (right < size && heap[right].getDistance() < heap[smallest].getDistance())
            smallest = right;

        if (smallest != i) {
            swap(i, smallest);
            minHeapify(smallest);
        }
    }

    private void swap(int a, int b) {
        PathNode temp = heap[a];
        heap[a] = heap[b];
        heap[b] = temp;
    }

    public boolean isEmpty() {
        return size == 0;
    }
}
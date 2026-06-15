class MyQueue {
    private int arr[];
    private int front, rear, capacity, currentSize;

    // Create Queue
    public MyQueue(int size) {
        arr = new int[size];
        capacity = size;
        front = 0;
        rear = -1;
        currentSize = 0;
    }

    // Enqueue (Add element)
    public void enqueue(int item) {
        if (currentSize == capacity) {
            System.out.println("Queue is empty! Cannot add.");
            return;
        }
        rear = (rear + 1) % capacity; // Cơ chế mảng vòng (Circular)
        arr[rear] = item;
        currentSize++;
        System.out.println("Enqueued: " + item);
    }

    // Dequeue and retrieve elements.
    public int dequeue() {
        if (isEmpty()) {
            System.out.println("Queue is empty!");
            return -1;
        }
        int temp = arr[front];
        front = (front + 1) % capacity;
        currentSize--;
        return temp;
    }

    // Empty check
    public boolean isEmpty() {
        return currentSize == 0;
    }
}
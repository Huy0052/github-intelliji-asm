class MyStack {
    private int arr[];
    private int top;
    private int capacity;

    // Create Stack
    public MyStack(int size) {
        arr = new int[size];
        capacity = size;
        top = -1; // -1 báo hiệu stack đang rỗng
    }

    // Add element (Push)
    public void push(int element) {
        if (top == capacity - 1) {
            System.out.println("Stack Overflow! Can't push.");
            return;
        }
        arr[++top] = element;
        System.out.println("Pushed: " + element);
    }

    // Remove and retrieve elements (Pop)
    public int pop() {
        if (isEmpty()) {
            System.out.println("Stack Underflow! Stack is empty!.");
            return -1;
        }
        return arr[top--];
    }

    // View the element at the top (Peek)
    public int peek() {
        if (!isEmpty()) {
            return arr[top];
        }
        return -1;
    }

    // Empty check
    public boolean isEmpty() {
        return top == -1;
    }
}
public class Main {
    public static void main(String[] args) {
        System.out.println("=== TEST LINKED LIST ===");
        MyList myList = new MyList();
        myList.add(10);
        myList.add(20);
        myList.add(30);
        myList.traverse();
        myList.delete(20);
        System.out.print("After deleting 20: ");
        myList.traverse();

        System.out.println("=== TEST STACK ===");
        MyStack myStack = new MyStack(5);
        myStack.push(100);
        myStack.push(200);
        myStack.push(300);
        System.out.println("Top element is: " + myStack.peek());
        System.out.println("Popped: " + myStack.pop());
        System.out.println("Top element after pop: " + myStack.peek());

        System.out.println("=== TEST QUEUE ===");
        MyQueue myQueue = new MyQueue(5);
        myQueue.enqueue(1);
        myQueue.enqueue(2);
        myQueue.enqueue(3);
        System.out.println("Dequeued: " + myQueue.dequeue());
        System.out.println("Dequeued next: " + myQueue.dequeue());
    }
}
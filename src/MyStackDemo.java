import java.util.NoSuchElementException;

class MyStack {

    private int[] arr;
    private int top;

    // Constructor
    public MyStack(int size) {
        arr = new int[size];
        top = -1;
    }

    // Push operation
    public void push(int value) {
        if (top == arr.length - 1) {
            System.out.println("Stack Overflow!");
            return;
        }

        arr[++top] = value;
        System.out.println(value + " pushed into stack.");
    }

    // Pop operation
    public int pop() {
        if (top == -1) {
            throw new NoSuchElementException("Stack is empty!");
        }

        return arr[top--];
    }

    // Display operation
    public void display() {
        if (top == -1) {
            System.out.println("Stack is empty.");
            return;
        }

        System.out.println("Stack elements (Top to Bottom):");

        for (int i = top; i >= 0; i--) {
            System.out.println(arr[i]);
        }
    }

    // Non-static Inner Iterator Class
    class StackIterator {

        private int current;

        public StackIterator() {
            current = top;
        }

        // Checks for next element
        public boolean hasNext() {
            return current >= 0;
        }

        // Returns next element
        public int next() {
            if (!hasNext()) {
                throw new NoSuchElementException(
                    "No more elements available!");
            }

            return arr[current--];
        }
    }

    // Creates iterator
    public StackIterator iterator() {
        return new StackIterator();
    }
}

// Main class
public class MyStackDemo {

    public static void main(String[] args) {

        MyStack stack = new MyStack(5);

        System.out.println("----- PUSH OPERATIONS -----");

        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.push(40);
        stack.push(50);

        // Test overflow
        stack.push(60);

        System.out.println();

        stack.display();

        System.out.println();

        // Iterator traversal
        MyStack.StackIterator iterator = stack.iterator();

        System.out.println("----- ITERATOR TRAVERSAL -----");

        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }

        // Test iterator exhaustion
        try {
            iterator.next();
        } catch (NoSuchElementException e) {
            System.out.println("Iterator Error: " + e.getMessage());
        }

        // Pop operations
        System.out.println("\n----- POP OPERATIONS -----");

        for (int i = 0; i < 5; i++) {
            System.out.println(stack.pop() + " popped from stack.");
        }

        // Test underflow
        try {
            stack.pop();
        } catch (NoSuchElementException e) {
            System.out.println("Stack Error: " + e.getMessage());
        }

        System.out.println("\nProgram completed successfully.");
    }
}

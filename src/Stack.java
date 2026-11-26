/**
 * Custom Stack implementation using a manually created Singly Linked List.
 *
 * Follows the LIFO (Last In, First Out) principle:
 * - Elements are inserted and removed only from the top of the stack.
 * - The 'top' pointer acts as the head of the singly linked list, allowing
 *   O(1) time complexity for push, pop, peek, isEmpty, and size operations.
 *
 * No Java Collection Framework classes or built-in Stack classes are used.
 *
 * @author Gaurav Kumar (@gauravbaghel18 - https://github.com/gauravbaghel18)
 */
public class Stack {
    private Node top;
    private int size;

    /**
     * Constructs an empty Stack with top set to null and size set to 0.
     */
    public Stack() {
        this.top = null;
        this.size = 0;
    }

    /**
     * Inserts a new element at the top of the stack.
     *
     * Steps:
     * 1. Create a new node with the given data.
     * 2. Point the new node's next reference to the current top.
     * 3. Update top to refer to the new node.
     * 4. Increment size.
     *
     * Time Complexity: O(1)
     *
     * @param data the integer value to push onto the stack
     */
    public void push(int data) {
        Node newNode = new Node(data);
        newNode.next = top;
        top = newNode;
        size++;
    }

    /**
     * Removes and returns the top element of the stack.
     * If the stack is empty, prints "Stack Underflow" and returns -1.
     *
     * Time Complexity: O(1)
     *
     * @return the removed top element, or -1 if the stack is empty
     */
    public int pop() {
        if (isEmpty()) {
            System.out.println("Stack Underflow");
            return -1;
        }
        int poppedData = top.data;
        top = top.next;
        size--;
        return poppedData;
    }

    /**
     * Returns the top element of the stack without removing it.
     * If the stack is empty, prints "Stack is empty" and returns -1.
     *
     * Time Complexity: O(1)
     *
     * @return the top element, or -1 if the stack is empty
     */
    public int peek() {
        if (isEmpty()) {
            System.out.println("Stack is empty");
            return -1;
        }
        return top.data;
    }

    /**
     * Checks whether the stack has no elements.
     *
     * Time Complexity: O(1)
     *
     * @return true if the stack is empty, false otherwise
     */
    public boolean isEmpty() {
        return top == null;
    }

    /**
     * Returns the total number of elements currently in the stack.
     *
     * Time Complexity: O(1)
     *
     * @return current number of elements in the stack
     */
    public int size() {
        return size;
    }

    /**
     * Displays all elements in the stack from top to bottom using arrows.
     *
     * Time Complexity: O(n)
     */
    public void display() {
        if (isEmpty()) {
            System.out.println("Stack is empty (top -> null)");
            return;
        }

        Node current = top;
        System.out.print("Stack (top -> bottom): ");
        while (current != null) {
            System.out.print(current.data + " -> ");
            current = current.next;
        }
        System.out.println("null");
    }

    /**
     * Package-private accessor for the top node, used by linked-list-based
     * stack algorithms such as finding the middle element.
     *
     * @return the head (top) Node of the underlying singly linked list
     */
    Node getTop() {
        return top;
    }
}

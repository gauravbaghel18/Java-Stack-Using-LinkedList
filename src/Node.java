/**
 * Represents a single node in a Singly Linked List used to implement a Stack.
 *
 * Each node stores an integer value (data) and a reference (next)
 * pointing to the node below it in the stack.
 *
 * @author Gaurav Kumar (@gauravbaghel18 - https://github.com/gauravbaghel18)
 */
public class Node {
    int data;
    Node next;

    /**
     * Constructs a new Node with the given integer data.
     * The next reference is initialized to null.
     *
     * @param data the integer value to store in this node
     */
    public Node(int data) {
        this.data = data;
        this.next = null;
    }
}
